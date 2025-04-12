package org.dromara.web.service;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.web.config.CommonYmlConfig;
import org.dromara.web.device.iot.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @ClassName : IotService
 * @Author : ZZC
 * @Date : 2024/7/26 16:34
 * @Discription : iot相关服务
 **/
@Service
@Slf4j
public class IotService {
    @Resource
    private Cache<String, String> tokenCache;




    /**
     * 设备控制指令
     * @param deviceCode
     * @param cmd
     * @return
     */
    public String httpCtlPostSend(String deviceCode,String cmd){
        DeviceCtlDto dto = new DeviceCtlDto();
        DeviceCtlDto.Params params = new DeviceCtlDto.Params();
        params.setCommand(cmd);
        dto.setParams(params);
        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("deviceId",deviceCode);
        return postSendWithParam(CommonYmlConfig.URL_IOT_OPERATE, paramMap, JSON.toJSONString(dto));
    }

    /**
     * 单独修改wifi
     * @param deviceCode
     * @param cmd
     * @return
     */
    public String httpCtlPostWifiSend(String deviceCode,String cmd){
        DeviceWifiCtlDto dto = new DeviceWifiCtlDto();
        DeviceWifiCtlDto.Params params = new DeviceWifiCtlDto.Params();
        params.setWifireset(cmd);
        dto.setParams(params);
        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("deviceId",deviceCode);
        return postSendWithParam(CommonYmlConfig.URL_IOT_OPERATE, paramMap, JSON.toJSONString(dto));
    }

    /**
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    public DeviceMsgDto httpTelemetryGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("entityType","DEVICE");
        map.put("entityId",deviceCode);
        String send = getSend(CommonYmlConfig.URL_IOT_TELEMETRY, map);
        if (send.startsWith("{\"status\":") || "Device with requested id wasn't found!".equals(send)) return null;
        JSONObject jsonObject = JSON.parseObject(send);
        //转换
        Map<String, String> resultMap = new HashMap<>();
        for (String key : jsonObject.keySet()) {
            JSONObject valueObj = jsonObject.getJSONArray(key).getJSONObject(0);
            String value = valueObj.getString("value");
            resultMap.put(key, value);
        }

        DeviceMsgDto result = new DeviceMsgDto();

        result.setAutomaticDoorClosingSwitch(Boolean.valueOf(resultMap.get("AutomaticDoorClosingSwitch")==null?"false":resultMap.get("AutomaticDoorClosingSwitch")));
        result.setAutomaticDoorClosingTime(Integer.valueOf(resultMap.get("AutomaticDoorClosingTime")==null?"-1":resultMap.get("AutomaticDoorClosingTime")));
        result.setDoorRunningTimesSwitch(Boolean.valueOf(resultMap.get("DoorRunningTimesSwitch")==null?"false":resultMap.get("DoorRunningTimesSwitch")));
        result.setResidualCountDown(Integer.valueOf(resultMap.get("ResidualCountDown")==null?"-1":resultMap.get("ResidualCountDown")));
        result.setDoorRunningTimes(Integer.valueOf(resultMap.get("DoorRunningTimes")==null?"-1":resultMap.get("DoorRunningTimes")));
        result.setGarageException(Integer.valueOf(resultMap.get("GarageException")==null?"-1":resultMap.get("GarageException")));
        result.setCountDownConfig(Integer.valueOf(resultMap.get("CountDownConfig")==null?"-1":resultMap.get("CountDownConfig")));
        result.setLightSwitch(Boolean.valueOf(resultMap.get("LightSwitch")==null?"false":resultMap.get("LightSwitch")));
        result.setRemindCloseDoorConfig(Integer.valueOf(resultMap.get("RemindCloseDoorConfig")==null?"-1":resultMap.get("RemindCloseDoorConfig")));
        result.setRemindCloseDoorSwitch(Boolean.valueOf(resultMap.get("RemindCloseDoorSwitch")==null?"false":resultMap.get("RemindCloseDoorSwitch")));
        result.setPartOpenConfig(Integer.valueOf(resultMap.get("PartOpenConfig")==null?"-1":resultMap.get("PartOpenConfig")));
        result.setPartOpenSwitch(Boolean.valueOf(resultMap.get("PartOpenSwitch")==null?"false":resultMap.get("PartOpenSwitch")));
        result.setOpenPercentage(Integer.valueOf(resultMap.get("OpenPercentage")==null?"-1":resultMap.get("OpenPercentage")));
        result.setWorkState(Integer.valueOf(resultMap.get("WorkState")==null?"-1":resultMap.get("WorkState")));
        result.setRouteCorrectStatus(Boolean.valueOf(resultMap.get("RouteCorrectStatus")==null?"false":resultMap.get("RouteCorrectStatus")));
        result.setBounceSensitivity(Integer.valueOf(resultMap.get("BounceSensitivity")==null?"-1":resultMap.get("BounceSensitivity")));
        result.setIRSwitch(Boolean.valueOf(resultMap.get("IRSwitch")==null?"false":resultMap.get("IRSwitch")));
        result.setWarningStatus(Integer.valueOf(resultMap.get("warningStatus")==null?"-1":resultMap.get("warningStatus")));

        result.setCheckCodeStatus(Integer.valueOf(resultMap.get("checkCodeStatus")==null?"-1":resultMap.get("checkCodeStatus")));
        result.setCheckCodeStatusStr(MessageUtils.message("checkCodeStatusStr.name"+result.getCheckCodeStatus()));
        result.setRfcNumber(Integer.valueOf(resultMap.get("RFControllorNumber")==null?"-1":resultMap.get("RFControllorNumber")));
//        String duiMa = resultMap.get("RFControllor");
//        int duiMaStatus = "paired".equals(duiMa)?1:"failed".equals(duiMa)?2:"erasing".equals(duiMa)?3:"erased".equals(duiMa)?4:"pairing".equals(duiMa)?0:-1;
//        result.setDuiMaStatus(duiMaStatus);//对码状态
        return result;
    }

    /**
     * 获取服务端属性信息
     * @param deviceCode
     * @return
     */
    public DeviceServerMsgDto httpServerGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("entityType","DEVICE");
        map.put("entityId",deviceCode);
        map.put("scope","SERVER_SCOPE");
        String send = getSend(CommonYmlConfig.URL_IOT_SCOPE_ATTRIBUTE + "?keys=active", map);
        log.info("设备信息获取成功,设备编号：{}，IOT接口返回：{}", deviceCode, send);
        if (send.startsWith("{")) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        JSONArray jsonObject = null;
        try {
            jsonObject = JSON.parseArray(send);
        } catch (Exception e) {
            log.error("服务端属性获取：设备信息获取失败,请检查设备编号是否正确,设备编号：{}，IOT接口返回：{}", deviceCode, send);
            throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        }
        String resultString = JSON.toJSONString(jsonObject.get(0));
        Object value = JSON.parseObject(resultString).get("value");
        DeviceServerMsgDto result = new DeviceServerMsgDto();
        result.setLineStatus(Boolean.valueOf(value.toString()));
        return result;
    }

    /**
     * 获取客户端属性信息
     * @param deviceCode
     * @return
     */
    public DeviceClientMsgDto httpClientGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("entityType","DEVICE");
        map.put("entityId",deviceCode);
        map.put("scope","CLIENT_SCOPE");
        String send = getSend(CommonYmlConfig.URL_IOT_SCOPE_ATTRIBUTE + "?keys=equipmentType,serializableNum,modelVersion,mcuVersion,ssid", map);
//        String send = getSend(CommonYmlConfig.URL_IOT_SCOPE_ATTRIBUTE + "?keys=", map);
        log.info("客户端属性获取：设备信息获取成功,设备编号：{}，IOT接口返回：{}", deviceCode, send);
        if (send.startsWith("{")) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        JSONArray jsonObject = null;
        try {
            jsonObject = JSON.parseArray(send);
        } catch (Exception e) {
            log.error("设备信息获取失败,请检查设备编号是否正确,设备编号：{}，IOT接口返回：{}", deviceCode, send);
            throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        }

        DeviceClientMsgDto result = new DeviceClientMsgDto();
        for (int i = 0; i < jsonObject.size(); i++) {
            String resultString = JSON.toJSONString(jsonObject.get(i));
            Object value = JSON.parseObject(resultString).get("key");
            if (Objects.isNull(value)|| StringUtils.isBlank(value.toString())) continue;
            String key = value.toString();
            if (key.equals("equipmentType")){
                result.setEquipmentType(JSON.parseObject(resultString).getString("value"));
            }else if (key.equals("serializableNum")){
                result.setSerializableNum(JSON.parseObject(resultString).getString("value"));
            }else if (key.equals("modelVersion")){
                result.setModelVersion(JSON.parseObject(resultString).getString("value"));
            }else if (key.equals("mcuVersion")){
                result.setMcuVersion(JSON.parseObject(resultString).getString("value"));
            }else if (key.equals("ssid")){
                result.setWifiName(JSON.parseObject(resultString).getString("value"));
            }
        }
        return result;
    }


    /**
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    public DeviceDto httpDeviceGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("deviceId",deviceCode);
        String send = getSend(CommonYmlConfig.URL_IOT_DEVICE, map);
        JSONObject jsonObject = JSON.parseObject(send);
        DeviceDto deviceDto = jsonObject.toJavaObject(DeviceDto.class);
        if (deviceDto.getId()==null) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        return deviceDto;
    }

    /**
     * 根据设备名称获取获取设备信息
     * @param deviceName
     * @return
     */
    public DeviceByDeviceName apiTenantDevicesByName(String deviceName){
        Map<String, String> map = new HashMap<>();
        map.put("deviceName",deviceName);
        String send = getSend(CommonYmlConfig.URL_IOT_DEVICE_BY_NAME, map);
        JSONObject jsonObject = JSON.parseObject(send);
        DeviceByDeviceName deviceDto = jsonObject.toJavaObject(DeviceByDeviceName.class);
        if (deviceDto.getId()==null) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        return deviceDto;
    }



    /**
     * 获取最新资源包
     * @param deviceProfileId
     * @return
     */
    public DeviceOtaPackages httpOtaLastPackages(String deviceProfileId){
        Map<String, String> map = new HashMap<>();
        map.put("deviceProfileId",deviceProfileId);
        String send = getSend(CommonYmlConfig.URL_IOT_ota_otaPackages, map);
        JSONObject jsonObject = JSONObject.parseObject(send);
        String data = jsonObject.getString("data");
        List<DeviceOtaPackages> deviceOtaPackages = JSON.parseArray(data, DeviceOtaPackages.class);
        DeviceOtaPackages deviceDto = deviceOtaPackages.get(0);
        if (deviceDto.getId()==null) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        return deviceDto;
    }

    /**
     * 获取所有资源包
     * @param deviceProfileId
     * @return
     */
    public List<DeviceOtaPackages> httpOtaPackages(String deviceProfileId){
        Map<String, String> map = new HashMap<>();
        map.put("deviceProfileId",deviceProfileId);
        String send = getSend(CommonYmlConfig.URL_IOT_ota_otaPackages, map);
        JSONObject jsonObject = JSONObject.parseObject(send);
        String data = jsonObject.getString("data");
        List<DeviceOtaPackages> deviceOtaPackages = JSON.parseArray(data, DeviceOtaPackages.class);
        return deviceOtaPackages;
    }

    /**
     * 查询设备凭证
     * @param deviceId
     * @return
     */
    public DeviceCredentials httpCredentials(String deviceId){
        Map<String, String> map = new HashMap<>();
        map.put("deviceId",deviceId);
        String send = getSend(CommonYmlConfig.URL_IOT_ota_credentials, map);
        JSONObject jsonObject = JSON.parseObject(send);
        DeviceCredentials deviceDto = jsonObject.toJavaObject(DeviceCredentials.class);
        if (deviceDto.getId()==null) throw new RuntimeException(MessageUtils.message("message.fault.device.notfound"));
        return deviceDto;
    }

    /**
     * 查询设备凭证
     */
    public String httpPostUpdateOta(String accessToken,DeviceDto dto){
        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("accessToken",accessToken);
        return postSendWithParam(CommonYmlConfig.URL_IOT_ota_updateOta, paramMap, JSON.toJSONString(dto));
    }



    public String getToken() {
        String token = tokenCache.getIfPresent("token");
        if (token == null){
            token = login();
            tokenCache.put("token", token);
        }
        return token;
    }

    private String login() {
        String baseUrl = CommonYmlConfig.URL_IOT_BASEURL;
        String token;
        String longinUrl = "/api/auth/login";
        Map<String, Object> map = new HashMap<>();
        map.put("username", CommonYmlConfig.URL_IOT_USERNAME);
        map.put("password", CommonYmlConfig.URL_IOT_PASSWORD);
        String loginPath = baseUrl + longinUrl;
        HttpRequest request = HttpUtil.createPost(loginPath);
        HttpResponse execute = request.body(JSON.toJSONString(map)).execute();
        String loginBody = execute.body();
        JSONObject jsonObject = JSONObject.parseObject(loginBody);
        token = jsonObject.getString("token");
        return token;
    }

    /**
     * 发送get请求
     * @param contextPath
     * @param pathParam
     * @return
     */
    public String getSend(String contextPath, Map<String, String> pathParam) {
        String baseUrl = CommonYmlConfig.URL_IOT_BASEURL;
        String token = getToken();
        for (Map.Entry<String, String> entry : pathParam.entrySet()) {
            contextPath = contextPath.replace("{"+entry.getKey()+"}",entry.getValue());
        }
        String url = baseUrl + contextPath;
        HttpRequest httpRequest = HttpUtil.createGet(url).header("X-Authorization", "Bearer " + token);
        HttpResponse resultResponse = httpRequest.execute();
        return resultResponse.body();
    }

    /**
     * 发送get请求
     * @param contextPath
     * @param pathParam
     * @return
     */
    public String getSendWithParam(String contextPath, Map<String, String> pathParam, Map<String, Object> paramMap) {
        String baseUrl = CommonYmlConfig.URL_IOT_BASEURL;
        String token = getToken();
        for (Map.Entry<String, String> entry : pathParam.entrySet()) {
            contextPath = contextPath.replace("{"+entry.getKey()+"}",entry.getValue());
        }
        String url = baseUrl + contextPath;
        HttpRequest httpRequest = HttpUtil.createGet(url).header("X-Authorization", "Bearer " + token);
        httpRequest.form(paramMap);
        HttpResponse resultResponse = httpRequest.execute();
        return resultResponse.body();
    }


    /**
     * 发送post请求
     * @param contextPath
     * @param pathParam
     * @return
     */
    public String postSendWithParam(String contextPath, Map<String, String> pathParam, String paramBody) {
        String baseUrl = CommonYmlConfig.URL_IOT_BASEURL;
        String token = getToken();
        for (Map.Entry<String, String> entry : pathParam.entrySet()) {
            contextPath = contextPath.replace("{"+entry.getKey()+"}",entry.getValue());
        }
        String url = baseUrl + contextPath;
        HttpRequest httpRequest = HttpUtil.createPost(url).header("X-Authorization", "Bearer " + token);
        httpRequest.body(paramBody);
        HttpResponse resultResponse = httpRequest.execute();
        return resultResponse.body();
    }

}
