package org.dromara.web.service;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.benmanes.caffeine.cache.Cache;
import org.dromara.web.config.CommonYmlConfig;
import org.dromara.web.device.DeviceCtlDto;
import org.javatuples.Pair;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName : IotService
 * @Author : ZZC
 * @Date : 2024/7/26 16:34
 * @Discription : iot相关服务
 **/
@Service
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
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    public String httpTelemetryGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("entityType","DEVICE");
        map.put("entityId",deviceCode);
        return getSend(CommonYmlConfig.URL_IOT_TELEMETRY, map);
    }

    /**
     * 获取服务端属性信息
     * @param deviceCode
     * @return
     */
    public String httpServerGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("entityType","DEVICE");
        map.put("entityId",deviceCode);
        return getSend(CommonYmlConfig.URL_IOT_SERVER_ATTRIBUTE, map);
    }


    /**
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    public String httpDeviceGetSend(String deviceCode){
        Map<String, String> map = new HashMap<>();
        map.put("deviceId",deviceCode);
        return getSend(CommonYmlConfig.URL_IOT_DEVICE, map);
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
        map.put("username", "tenant@thingsboard.org");
        map.put("password", "tenant");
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
