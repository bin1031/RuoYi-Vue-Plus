package org.dromara.web.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @Author zzc
 * @Date 17:02 2024/7/24
 * @Description 公共配置
 **/
@Data
@Component
public class CommonYmlConfig {

    public static String URL_IOT_BASEURL = "ip端口";
    public static String URL_IOT_SERVER_ATTRIBUTE = "服务器属性";
    public static String URL_IOT_TELEMETRY = "遥测";
    public static String URL_IOT_OPERATE = "操作控制";
    public static String URL_IOT_DEVICE = "设备信息";

    public String baseurl = "";
    public String serverAttribute = "";
    public String telemetry = "";
    public String operate = "";
    public String device = "";

    @Value("${iot.url.serverAttribute}")
    public String setServerAttribute(String serverAttribute) {
        return URL_IOT_SERVER_ATTRIBUTE = serverAttribute;
    }

    @Value("${iot.url.telemetry}")
    public String setTelemetry(String telemetry) {
        return URL_IOT_TELEMETRY = telemetry;
    }

    @Value("${iot.url.operate}")
    public String setOperate(String operate) {
        return URL_IOT_OPERATE = operate;
    }

    @Value("${iot.baseurl}")
    public String setBase(String baseurl) {
        return URL_IOT_BASEURL = baseurl;
    }

    @Value("${iot.url.device}")
    public String setDevice(String device) {
        return URL_IOT_DEVICE = device;
    }
}
