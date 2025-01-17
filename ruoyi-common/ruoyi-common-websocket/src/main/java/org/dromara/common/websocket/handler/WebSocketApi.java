package org.dromara.common.websocket.handler;


import org.dromara.common.core.domain.model.LoginUser;

/**
 * @ClassName : WebSocketApi
 * @Author : ZZC
 * @Date : 2024/11/16 19:06
 * @Description :
 **/
//@Service
public interface WebSocketApi {
    void dealWithDetailMsg(LoginUser loginUser, String msg);
    void dealWithDetailMsg2(LoginUser loginUser, String msg,int type);
    void dealWithListMsg(LoginUser loginUser, String msg);
    void dealWithListMsg2(LoginUser loginUser, String msg,int type);
}
