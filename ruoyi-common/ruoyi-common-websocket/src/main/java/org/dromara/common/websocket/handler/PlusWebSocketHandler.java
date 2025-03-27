package org.dromara.common.websocket.handler;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.websocket.constant.WebSocketConstants;
import org.dromara.common.websocket.dto.WebSocketMessageDto;
import org.dromara.common.websocket.holder.WebSocketSessionHolder;
import org.dromara.common.websocket.utils.WebSocketUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static org.dromara.common.websocket.constant.WebSocketConstants.LOGIN_USER_KEY;

/**
 * WebSocketHandler 实现类
 *
 * @author zendwang
 */
@Slf4j
@Service
public class PlusWebSocketHandler extends AbstractWebSocketHandler {
    @Autowired
    WebSocketApi webSocketApi;
    /**
     * 连接成功后
     */
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws IOException {
        LoginUser loginUser = (LoginUser) session.getAttributes().get(LOGIN_USER_KEY);
        if (ObjectUtil.isNull(loginUser)) {
            session.close(CloseStatus.BAD_DATA);
            log.info("[connect] invalid token received. sessionId: {}", session.getId());
            return;
        }
        String currentPath = Objects.requireNonNull(session.getUri()).getPath();
        Long userId = loginUser.getUserId();
        if (currentPath.contains(WebSocketConstants.detail)){
            WebSocketSessionHolder.addSession(Long.valueOf("5"+userId.toString().substring(1) ), session);
        }else if (currentPath.contains(WebSocketConstants.list)){
            WebSocketSessionHolder.addSession(Long.valueOf("6"+userId.toString().substring(1)), session);
        }else{
            WebSocketSessionHolder.addSession(userId, session);
        }

        log.info("[connect] sessionId: {},userId:{},userType:{}", session.getId(), userId, loginUser.getUserType());
    }




    /**
     * 处理接收到的文本消息
     *
     * @param session WebSocket会话
     * @param message 接收到的文本消息
     * @throws Exception 处理消息过程中可能抛出的异常
     */
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // 从WebSocket会话中获取登录用户信息
        log.info("socket：接受到消息 {}", message.getPayload());
        LoginUser loginUser = (LoginUser) session.getAttributes().get(LOGIN_USER_KEY);
        String currentPath = Objects.requireNonNull(session.getUri()).getPath();
        /*String lastPath = WebSocketSessionHolder.getSessions(loginUser.getUserId()).getUri().getPath();
        if (!currentPath.equals(lastPath)){
            WebSocketSessionHolder.addSession(loginUser.getUserId(), session);
        }*/
        String payload = message.getPayload();
        if (currentPath.contains(WebSocketConstants.detail)){
            webSocketApi.dealWithDetailMsg2(loginUser, payload,1);

        } else if (currentPath.contains(WebSocketConstants.list)) {
            webSocketApi.dealWithListMsg2(loginUser, payload,1);

        } else {
            // 创建WebSocket消息DTO对象
            WebSocketMessageDto webSocketMessageDto = new WebSocketMessageDto();
            webSocketMessageDto.setSessionKeys(List.of(loginUser.getUserId()));
            webSocketMessageDto.setMessage(payload);
            WebSocketUtils.publishMessage(webSocketMessageDto);
        }

    }

    /**
     * 处理接收到的二进制消息
     *
     * @param session WebSocket会话
     * @param message 接收到的二进制消息
     * @throws Exception 处理消息过程中可能抛出的异常
     */
    @Override
    protected void handleBinaryMessage(WebSocketSession session, BinaryMessage message) throws Exception {
        super.handleBinaryMessage(session, message);
    }

    /**
     * 处理接收到的Pong消息（心跳监测）
     *
     * @param session WebSocket会话
     * @param message 接收到的Pong消息
     * @throws Exception 处理消息过程中可能抛出的异常
     */
    @Override
    protected void handlePongMessage(WebSocketSession session, PongMessage message) throws Exception {
        WebSocketUtils.sendPongMessage(session);
    }

    /**
     * 处理WebSocket传输错误
     *
     * @param session   WebSocket会话
     * @param exception 发生的异常
     * @throws Exception 处理过程中可能抛出的异常
     */
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        // 当WebSocket发生传输错误时调用，比如网络问题导致连接断开
        // 这里可以认为是客户端断开连接，因为服务端无法主动抛出传输错误
        log.info("websocket连接-网络-客户端断开连接，错误信息：" + exception.getMessage());
        log.error("[transport error] sessionId: {} , exception:{}", session.getId(), exception.getMessage());
        super.handleTransportError(session, exception);
    }

    /**
     * 在WebSocket连接关闭后执行清理操作
     *
     * @param session WebSocket会话
     * @param status  关闭状态信息
     */
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        LoginUser loginUser = (LoginUser) session.getAttributes().get(LOGIN_USER_KEY);
        if (ObjectUtil.isNull(loginUser)) {
            log.info("[disconnect] invalid token received. sessionId: {}", session.getId());
            return;
        }
        // 当WebSocket连接关闭时调用
        if (status.equals(CloseStatus.SERVER_ERROR)) {
            // 服务端断开连接，比如服务端代码中调用了session.close()
            log.info("websocket连接-服务端-断开连接，关闭状态：" + status);
        } else {
            // 客户端断开连接，比如客户端调用了close方法
            log.info("websocket连接-客户端-断开连接，关闭状态：" + status);
        }
        super.afterConnectionClosed(session, status);

        String currentPath = session.getUri().getPath();
        Long userId = loginUser.getUserId();
        if (currentPath.contains(WebSocketConstants.detail)){
            WebSocketSessionHolder.removeSession(Long.valueOf("5"+userId.toString().substring(1)));
        }else if (currentPath.contains(WebSocketConstants.list)){
            WebSocketSessionHolder.removeSession(Long.valueOf("6"+userId.toString().substring(1)));
        }else{
            WebSocketSessionHolder.removeSession(userId);
        }
//        WebSocketSessionHolder.removeSession(loginUser.getUserId());
        log.info("[disconnect] sessionId: {},userId:{},userType:{}", session.getId(), userId, loginUser.getUserType());
    }

    /**
     * 指示处理程序是否支持接收部分消息
     *
     * @return 如果支持接收部分消息，则返回true；否则返回false
     */
    @Override
    public boolean supportsPartialMessages() {
        return false;
    }


}
