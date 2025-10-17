package org.dromara.common.sse.core;

import lombok.Getter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.lang.ref.WeakReference;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

/**
 * SseEmitterDelayed 是一个用于延迟队列 (DelayQueue) 的包装类，
 * 用于管理 SSE (Server-Sent Events) 连接的超时处理
 * <p>
 * 核心思路：
 * - 每个用户的 SSE 连接用一个 WeakReference 包装，避免内存泄漏
 * - 实现 Delayed 接口，允许放入 DelayQueue，根据 expireAt 控制超时
 * - 可在 DelayQueue 中统一处理过期的 SSE 连接，释放资源
 *
 * @author AprilWind
 */
@Getter
public class SseEmitterDelayed implements Delayed {

    /**
     * 用户ID，用于标识该 SSE 连接属于哪个用户
     */
    private final Long userId;

    /**
     * 用于标识 SSE 连接的唯一令牌，通常用于前端校验
     */
    private final String token;

    /**
     * SSE 连接的弱引用，避免延迟队列持有强引用导致内存泄漏
     */
    private final WeakReference<SseEmitter> emitterRef;

    /**
     * 该连接的过期时间戳（毫秒），到达该时间后可视为超时
     */
    private volatile long expireAt;

    /**
     * 构造函数
     *
     * @param userId  用户ID
     * @param token   连接的唯一标识
     * @param emitter 对应的 SseEmitter 对象
     * @param delay   延迟时长
     * @param unit    延迟单位
     */
    public SseEmitterDelayed(Long userId, String token, SseEmitter emitter, long delay, TimeUnit unit) {
        this.userId = userId;
        this.token = token;
        this.emitterRef = new WeakReference<>(emitter);
        // expireAt = 当前时间 + 延迟时间
        this.expireAt = Instant.now().toEpochMilli() + unit.toMillis(delay);
    }

    /**
     * 续期当前延迟任务的到期时间
     *
     * @param delay 延迟时长（例如 30 表示 30 秒）
     * @param unit  时间单位（如秒、分钟等）
     */
    public void renew(long delay, TimeUnit unit) {
        this.expireAt = System.currentTimeMillis() + unit.toMillis(delay);
    }

    /**
     * 获取剩余延迟时间
     *
     * @param unit 时间单位
     * @return 剩余时间
     */
    @Override
    public long getDelay(TimeUnit unit) {
        return unit.convert(expireAt - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    /**
     * 按 expireAt 时间排序，DelayQueue 内部使用
     *
     * @param o 另一个 Delayed 对象
     * @return 比较结果
     */
    @Override
    public int compareTo(Delayed o) {
        return Long.compare(this.expireAt, ((SseEmitterDelayed) o).expireAt);
    }

    /**
     * 重写 hashCode 方法，基于 userId 和 token
     * 保证在集合中正确比较
     */
    @Override
    public int hashCode() {
        return Objects.hash(userId, token);
    }

}
