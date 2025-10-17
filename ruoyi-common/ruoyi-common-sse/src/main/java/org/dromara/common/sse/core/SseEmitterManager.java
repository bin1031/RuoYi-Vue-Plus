package org.dromara.common.sse.core;

import cn.hutool.core.map.MapUtil;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.sse.config.SseProperties;
import org.dromara.common.sse.dto.SseMessageDto;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;

/**
 * 管理 Server-Sent Events (SSE) 连接
 *
 * @author Lion Li
 */
@Slf4j
public class SseEmitterManager {

    /**
     * 订阅的频道
     */
    private final static String SSE_TOPIC = "global:sse";

    private final static Map<Long, Map<String, WeakReference<SseEmitter>>> USER_TOKEN_EMITTERS = new ConcurrentHashMap<>();

    /**
     * 延迟检测队列
     */
    private static final DelayQueue<SseEmitterDelayed> DELAY_QUEUE = new DelayQueue<>();

    /**
     * 心跳事件
     */
    private static final SseEmitter.SseEventBuilder PING_EVENT = SseEmitter.event().comment("ping");

    private final SseProperties PROPERTIES = SpringUtils.getBean(SseProperties.class);

    /**
     * 清理线程池
     */
    private final ScheduledExecutorService CLEANER =
        Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "SSE-Cleaner");
            t.setDaemon(true);
            return t;
        });

    @PostConstruct
    public void init() {
        log.info("SSE 管理器启动 -> 检查间隔: {} 秒, 心跳间隔: {} 秒",
            PROPERTIES.getCheckIntervalSeconds(), PROPERTIES.getHeartbeatSeconds());

        CLEANER.scheduleWithFixedDelay(
            this::processDelayQueue,
            PROPERTIES.getCheckIntervalSeconds(),
            PROPERTIES.getCheckIntervalSeconds(),
            PROPERTIES.getUnit()
        );
    }

    @PreDestroy
    public void destroy() {
        CLEANER.shutdownNow();
        USER_TOKEN_EMITTERS.clear();
        DELAY_QUEUE.clear();
        log.info("SSE 管理器已关闭");
    }

    /**
     * 处理延迟队列中的到期 SSE 任务
     * 作用：
     * 1. 移除已经失效的 SSEEmitter
     * 2. 对存活的 SSEEmitter 延迟续期，保证心跳检测
     */
    private void processDelayQueue() {
        try {
            // 获取当前时间戳，用于判断任务是否到期
            long now = System.currentTimeMillis();
            SseEmitterDelayed task;

            // 循环处理队列中已经到期的任务
            // peek() 获取队首任务，但不移除
            while ((task = DELAY_QUEUE.peek()) != null && task.getExpireAt() <= now) {
                // 队首任务已到期，真正取出
                DELAY_QUEUE.poll(); // 从队列中移除任务

                WeakReference<SseEmitter> ref = task.getEmitterRef();
                SseEmitter emitter = ref.get();

                if (emitter == null || isEmitterDead(emitter)) {
                    // Emitter 已被 GC 或已关闭，断开连接并从管理器移除
                    this.disconnect(task.getUserId(), task.getToken());
                } else {
                    // 直接更新到期时间，放回队列
                    task.renew(PROPERTIES.getHeartbeatSeconds(), PROPERTIES.getUnit());
                    DELAY_QUEUE.offer(task);
                }
            }
        } catch (Exception e) {
            log.error("SSE延迟队列处理异常", e);
        }
    }

    /**
     * 建立与指定用户的 SSE 连接
     *
     * @param userId 用户的唯一标识符，用于区分不同用户的连接
     * @param token  用户的唯一令牌，用于识别具体的连接
     * @return 返回一个 SseEmitter 实例，客户端可以通过该实例接收 SSE 事件
     */
    public SseEmitter connect(Long userId, String token) {
        if (userId == null || token == null) {
            throw new IllegalArgumentException("userId and token cannot be null");
        }
        // 从 USER_TOKEN_EMITTERS 中获取或创建当前用户的 SseEmitter 映射表（ConcurrentHashMap）
        // 每个用户可以有多个 SSE 连接，通过 token 进行区分
        Map<String, WeakReference<SseEmitter>> emitters =
            USER_TOKEN_EMITTERS.computeIfAbsent(userId, k -> new ConcurrentHashMap<>());

        // 如果已有旧连接，则先断开
        emitters.remove(token);

        // 创建一个新的 SseEmitter 实例，超时时间设置为一天 避免连接之后直接关闭浏览器导致连接停滞
        SseEmitter emitter = new SseEmitter(86400000L);

        emitters.put(token, new WeakReference<>(emitter));

        // 三种事件统一处理
        Runnable removeTask = () -> disconnect(userId, token);
        emitter.onCompletion(removeTask);
        emitter.onTimeout(removeTask);
        emitter.onError(e -> removeTask.run());

        // 延迟清理
        DELAY_QUEUE.offer(new SseEmitterDelayed(userId, token, emitter,
            PROPERTIES.getHeartbeatSeconds(), PROPERTIES.getUnit()));

        try {
            // 向客户端发送一条连接成功的事件
            emitter.send(SseEmitter.event().comment("connected"));
        } catch (IOException e) {
            log.warn("SSE连接发送初始事件失败 userId={}, token={}", userId, token, e);
            disconnect(userId, token);
        }
        return emitter;
    }

    /**
     * 断开指定用户的 SSE 连接
     *
     * @param userId 用户的唯一标识符，用于区分不同用户的连接
     * @param token  用户的唯一令牌，用于识别具体的连接
     */
    public void disconnect(Long userId, String token) {
        if (userId == null || token == null) {
            return;
        }
        Map<String, WeakReference<SseEmitter>> emitters = USER_TOKEN_EMITTERS.get(userId);
        if (MapUtil.isEmpty(emitters)) {
            USER_TOKEN_EMITTERS.remove(userId);
            return;
        }

        WeakReference<SseEmitter> ref = emitters.remove(token);
        if (ref != null) {
            SseEmitter emitter = ref.get();
            if (emitter != null) {
                try {
                    emitter.send(SseEmitter.event().comment("disconnected"));
                    emitter.complete();
                } catch (Exception ignore) {
                }
            }
        }

        if (emitters.isEmpty()) {
            USER_TOKEN_EMITTERS.remove(userId);
        }
        log.debug("SSE连接移除并断开 userId={}, token={}", userId, token);
    }

    /**
     * 心跳检测 Emitter 是否已关闭
     */
    private static boolean isEmitterDead(SseEmitter emitter) {
        try {
            emitter.send(PING_EVENT);
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * 订阅SSE消息主题，并提供一个消费者函数来处理接收到的消息
     *
     * @param consumer 处理SSE消息的消费者函数
     */
    public void subscribeMessage(Consumer<SseMessageDto> consumer) {
        RedisUtils.subscribe(SSE_TOPIC, SseMessageDto.class, consumer);
    }

    /**
     * 向指定的用户会话发送消息
     *
     * @param userId  要发送消息的用户id
     * @param message 要发送的消息内容
     */
    public void sendMessage(Long userId, String message) {
        Map<String, WeakReference<SseEmitter>> emitters = USER_TOKEN_EMITTERS.get(userId);
        if (MapUtil.isEmpty(emitters)) {
            USER_TOKEN_EMITTERS.remove(userId);
            return;
        }
        emitters.forEach((token, ref) -> {
            SseEmitter emitter = ref.get();
            if (emitter != null) {
                try {
                    emitter.send(SseEmitter.event().name("message").data(message));
                } catch (Exception e) {
                    log.warn("SSE消息发送失败 userId={}, token={}", userId, token, e);
                    disconnect(userId, token);
                }
            } else {
                disconnect(userId, token);
            }
        });
    }

    /**
     * 本机全用户会话发送消息
     *
     * @param message 要发送的消息内容
     */
    public void sendMessage(String message) {
        USER_TOKEN_EMITTERS.keySet().forEach(userId -> sendMessage(userId, message));
    }

    /**
     * 发布SSE订阅消息
     *
     * @param sseMessageDto 要发布的SSE消息对象
     */
    public void publishMessage(SseMessageDto sseMessageDto) {
        RedisUtils.publish(SSE_TOPIC, sseMessageDto, consumer -> {
            log.info("SSE发送主题订阅消息topic:{} session keys:{} message:{}",
                SSE_TOPIC, sseMessageDto.getUserIds(), sseMessageDto.getMessage());
        });
    }

    /**
     * 向所有的用户发布订阅的消息(群发)
     *
     * @param message 要发布的消息内容
     */
    public void publishAll(String message) {
        SseMessageDto broadcastMessage = new SseMessageDto();
        broadcastMessage.setMessage(message);
        RedisUtils.publish(SSE_TOPIC, broadcastMessage, consumer -> {
            log.info("SSE发送主题订阅消息topic:{} message:{}", SSE_TOPIC, message);
        });
    }

}
