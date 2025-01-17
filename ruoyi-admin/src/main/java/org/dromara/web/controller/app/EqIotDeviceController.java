package org.dromara.web.controller.app;

import cn.dev33.satoken.annotation.SaIgnore;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.lock.annotation.Lock4j;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.websocket.holder.WebSocketSessionHolder;
import org.dromara.web.config.LastWebSocketParamDto;
import org.dromara.web.device.iot.DeviceByDeviceName;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.service.*;
import org.dromara.web.utils.WebSocketBusinessHandler;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.ScheduledExecutorService;

/**
 * app iot设备业务
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Log4j2
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/iot")
public class EqIotDeviceController extends BaseController {

    private final ScheduledExecutorService scheduledExecutorService;

    private final IEqEquipmentService eqEquipmentService;

    private final IotService iotService;

    private final IEqShareService shareService;

    private final WebSocketBusinessHandler webSocketBusinessHandler;

    @Resource
    private Cache<String, String> tokenCache;


    /**
     * 实时发送设备状态信息
     * 在设备状态变化的时候会实时推送设备信息到前端
     * @param eqEquipmentLogBo
     */
    /*@SaIgnore
    @PostMapping("/sendDeviceMsg")
    public void sendDeviceMsg(@RequestBody EqEquipmentLogBo eqEquipmentLogBo){
        String equipmentName = eqEquipmentLogBo.getEquipmentName();
        //设备id查询
        DeviceByDeviceName deviceByNameDto = iotService.apiTenantDevicesByName(equipmentName);//无信息会抛异常 无需判断
        if (deviceByNameDto==null) throw new RuntimeException("设备不存在");
        String equipmentCode = deviceByNameDto.getId().getId();
        //查询设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(equipmentCode);
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return;
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);

        Long userId = eqEquipmentVo.getUserId();
        //设备详情查询
        EqAppHomeBo bo = new EqAppHomeBo();
        bo.setEquipmentId(eqEquipmentVo.getEquipmentId());
        bo.setEquipmentCode(eqEquipmentVo.getEquipmentCode());
        EqEquipmentDetailVo deviceMsg = eqEquipmentService.getDeviceMsg(bo);

        //设备列表
        EqEquipmentBo eqEquipmentBo2 = new EqEquipmentBo();
        eqEquipmentBo2.setUserId(userId);
        List<EqEquipmentVo> list2 = eqEquipmentService.queryList(eqEquipmentBo2);
        eqEquipmentService.initEqEquipmentVo(list2);


        //查看设备被分享者
        EqShareBo shareBo = new EqShareBo();
        shareBo.setShareUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(shareBo);
        List<Long> userIds = new ArrayList<>();
        userIds.add(userId);
        if (CollUtil.isNotEmpty(eqShareVos)){
            for (EqShareVo eqShareVo : eqShareVos) {
                userIds.add(eqShareVo.getSharedUserId());
            }
        }
        //数据结构
        Map<String, Object> result = new HashMap<>();
        result.put("detail", deviceMsg);
        result.put("list", list2);

        //推送消息
        scheduledExecutorService.schedule(() -> {
            WebSocketMessageDto dto = new WebSocketMessageDto();
            dto.setMessage(JSONObject.toJSONString(result));
//            dto.setSessionKeys(List.of(userId));
            dto.setSessionKeys(userIds);
            WebSocketUtils.publishMessage(dto);
        }, 3, TimeUnit.SECONDS);

    }*/



    /**
     * 实时发送设备状态信息2
     * 改动版本v2
     * @param eqEquipmentLogBo
     */
    @SaIgnore
    @PostMapping("/sendDeviceMsg2")
    @Lock4j(keys = {"#eqEquipmentLogBo.equipmentName"}, expire = 30000, acquireTimeout = 1000)
    public void sendDeviceMsg2(@RequestBody EqEquipmentLogBo eqEquipmentLogBo) throws InterruptedException {
//        Thread.sleep(1000);
        /*String status = eqEquipmentLogBo.getStatus() + "";
        String statusCache = tokenCache.getIfPresent("status");
        if (StringUtils.isEmpty(statusCache)){
            tokenCache.put("status",status);
        }else {
            if (!statusCache.equals(status)){
                tokenCache.put("status",status);
            }else{
                return;
            }
        }*/
        String equipmentName = eqEquipmentLogBo.getEquipmentName();
        //设备id查询
        DeviceByDeviceName deviceByNameDto = iotService.apiTenantDevicesByName(equipmentName);//无信息会抛异常 无需判断
        if (deviceByNameDto==null) throw new RuntimeException("设备不存在");
        String equipmentCode = deviceByNameDto.getId().getId();
        //查询设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(equipmentCode);
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return;
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);

        Long userId = eqEquipmentVo.getUserId();
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(userId);

        //小优化 减少不必要查询。 后续可以让设备传设备id 减少iot查询 再通过初始redis来映射userId来减少数据库查询
        if (!WebSocketSessionHolder.existSession(Long.valueOf("5"+userId.toString().substring(1)))&&!WebSocketSessionHolder.existSession(Long.valueOf("6"+userId.toString().substring(1)))){
            log.info("app-Socket-{} 未上线",userId);
            return;
        }


        LastWebSocketParamDto dto = RedisUtils.getCacheObject(Constants.WEBSOCKET_METHOD+loginUser.getUserId());
        String param = JSONObject.toJSONString(dto.getBo());
        if (Constants.METHOD_EQ_DETAIL.equals(dto.getMethod())){
            String redisKey = Constants.METHOD_EQ_DETAIL + userId;
            Boolean isSent = RedisUtils.setObjectIfAbsent(redisKey, Constants.METHOD_EQ_DETAIL, Duration.ofMillis(1000));
            if (Boolean.TRUE.equals(isSent)) {
                webSocketBusinessHandler.dealWithDetailMsg2(loginUser,param,2);
            }
        }else if (Constants.METHOD_EQ_LIST.equals(dto.getMethod())){
            String redisKey = Constants.METHOD_EQ_LIST + userId;
            Boolean isSent = RedisUtils.setObjectIfAbsent(redisKey, Constants.METHOD_EQ_LIST, Duration.ofMillis(1000));
            if (Boolean.TRUE.equals(isSent)) {
                webSocketBusinessHandler.dealWithListMsg2(loginUser,param,2);
            }
        }else{
            System.out.println("无设备信息最新参数");
        }
    }

}

