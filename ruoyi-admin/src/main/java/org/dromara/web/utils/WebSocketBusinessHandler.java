package org.dromara.web.utils;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.websocket.constant.WebSocketConstants;
import org.dromara.common.websocket.dto.WebSocketMessageDto;
import org.dromara.common.websocket.handler.PlusWebSocketHandler;
import org.dromara.common.websocket.handler.WebSocketApi;
import org.dromara.common.websocket.holder.WebSocketSessionHolder;
import org.dromara.common.websocket.utils.WebSocketUtils;
import org.dromara.web.config.LastWebSocketParamDto;
import org.dromara.web.controller.app.EqDeviceController;
import org.dromara.web.controller.app.EqHomeController;
import org.dromara.web.domain.bo.EqAppHomeBo;
import org.dromara.web.domain.vo.EqEquipmentDetailVo;
import org.dromara.web.domain.vo.EqEquipmentVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.dromara.common.websocket.constant.WebSocketConstants.LOGIN_USER_KEY;

/**
 * @ClassName : WebSocketHandler
 * @Author : ZZC
 * @Date : 2024/11/16 18:54
 * @Description :
 **/
@Service
@Slf4j
public class WebSocketBusinessHandler implements WebSocketApi {

    @Autowired
    private EqDeviceController controller;

    @Autowired
    private EqHomeController homeController;

    @Override
    public void dealWithDetailMsg(LoginUser loginUser, String msg) {
        EqAppHomeBo bo = null;
        String sendMsg = "";
        try {
            bo = JSON.parseObject(msg, EqAppHomeBo.class);
            LastWebSocketParamDto dto = new LastWebSocketParamDto();
            dto.setMethod(Constants.METHOD_EQ_DETAIL);
            dto.setBo(bo);
            RedisUtils.setCacheObject(Constants.WEBSOCKET_METHOD+loginUser.getUserId(),dto);
        } catch (Exception e) {
            log.error("参数错误");
            sendMsg = "参数错误";
        }
        R<EqEquipmentDetailVo> deviceMsg = controller.getDeviceMsg(bo);
//        EqEquipmentDetailVo data = deviceMsg.getData();
        sendMsg = JSON.toJSONString(deviceMsg);
        sendMsg(sendMsg,loginUser.getUserId());
    }

    @Override
    public void dealWithListMsg(LoginUser loginUser, String msg) {
        EqAppHomeBo bo = null;
        String sendMsg = "";
        try {
            bo = JSON.parseObject(msg, EqAppHomeBo.class);
            LastWebSocketParamDto dto = new LastWebSocketParamDto();
            dto.setMethod(Constants.METHOD_EQ_LIST);
            dto.setBo(bo);
            RedisUtils.setCacheObject(Constants.WEBSOCKET_METHOD +loginUser.getUserId(),dto);
        } catch (Exception e) {
            log.error("参数错误");
            sendMsg = "参数错误";
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(0);
        pageQuery.setPageSize(100);
        TableDataInfo<EqEquipmentVo> list = homeController.listForWebSocket(bo, pageQuery,loginUser);
        sendMsg = JSON.toJSONString(list);
        sendMsg(sendMsg,loginUser.getUserId());
    }


    public void sendMsg(String msg,Long userId){
        WebSocketMessageDto dto = new WebSocketMessageDto();
        dto.setMessage(msg);
        dto.setSessionKeys(List.of(userId));
        WebSocketUtils.publishMessage(dto);
    }
}
