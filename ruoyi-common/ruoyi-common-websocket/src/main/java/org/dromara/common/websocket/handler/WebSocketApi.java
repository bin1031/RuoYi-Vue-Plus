package org.dromara.common.websocket.handler;


import org.dromara.common.core.domain.model.LoginUser;
import org.springframework.stereotype.Service;

/**
 * @ClassName : WebSocketApi
 * @Author : ZZC
 * @Date : 2024/11/16 19:06
 * @Description :
 **/
@Service
public interface WebSocketApi {
    void dealWithDetailMsg(LoginUser loginUser, String msg);
    void dealWithListMsg(LoginUser loginUser, String msg);
}
