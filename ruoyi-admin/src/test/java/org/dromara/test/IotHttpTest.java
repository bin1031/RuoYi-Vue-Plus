package org.dromara.test;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.dromara.web.config.CommonYmlConfig;
import org.dromara.web.device.iot.DeviceMsgDto;
import org.dromara.web.service.IotService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 断言单元测试案例
 *
 * @author Lion Li
 */
@DisplayName("测试http调用")
@SpringBootTest
public class IotHttpTest {

    @Resource
    private IotService iotService;

    @DisplayName("测试http调用")
    @Test
    public void testHttp() {
        String deviceCode = "4cd72020-2b11-11ef-890f-e7ba493dc999";
        String urlIotDevice = CommonYmlConfig.URL_IOT_DEVICE;
        String baseUrl = CommonYmlConfig.URL_IOT_BASEURL;
        String token = iotService.getToken();

        String url = baseUrl + urlIotDevice;
        url = url.replace("{deviceId}",deviceCode) ;

        HttpRequest httpRequest = HttpUtil.createGet(url).header("X-Authorization", "Bearer " + token);
        HttpResponse resultResponse = httpRequest.execute();
        String result = resultResponse.body();
        System.out.println(result);
    }



    private static String test() {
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

    @Test
    public void testMethod(){
//        String deviceCode = "4cd72020-2b11-11ef-890f-e7ba493dc999";
        String deviceCode = "4cd72020-2b11-11ef-890f-e7ba493dc999";
        String cmd = "{\"method\":\"zzctest\",\"params\":{\"switch\":\"on\"}}";

//        String result = iotService.httpCtlPostSend(deviceCode,cmd);
//        System.out.println(result);
//
        DeviceMsgDto result2 = iotService.httpTelemetryGetSend(deviceCode);
        System.out.println(result2);

//        DeviceDto result3 = iotService.httpDeviceGetSend(deviceCode);
//        System.out.println(result3);

//        String result4 = iotService.httpServerGetSend(deviceCode);
//        System.out.println(result4);
    }


}
