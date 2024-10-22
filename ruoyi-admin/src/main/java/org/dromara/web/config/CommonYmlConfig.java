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

    public static String URL_IOT_USERNAME = "iot用户名";
    public static String URL_IOT_PASSWORD = "iot密码";

    public static String URL_IOT_BASEURL = "ip端口";
    public static String URL_IOT_SCOPE_ATTRIBUTE = "作用域属性";
    public static String URL_IOT_TELEMETRY = "遥测";
    public static String URL_IOT_OPERATE = "操作控制";
    public static String URL_IOT_DEVICE = "设备信息";
    public static String URL_IOT_DEVICE_BY_NAME = "设备名称查询设备信息";

    public static String URL_IOT_ota_otaPackages = "查询ota升级包";
    public static String URL_IOT_ota_credentials = "获取凭证";
    public static String URL_IOT_ota_updateOta = "更新ota";

    public String username = "";
    public String password = "";

    public String baseurl = "";
    public String scopeAttribute = "";
    public String telemetry = "";
    public String operate = "";
    public String device = "";
    public String deviceByName = "";

    public String otaPackages = "";
    public String credentials = "";
    public String updateOta = "";

    @Value("${iot.username}")
    public String setUsername(String username) {
        return URL_IOT_USERNAME = username;
    }
    @Value("${iot.password}")
    public String setPassword(String password) {
        return URL_IOT_PASSWORD = password;
    }

    @Value("${iot.url.scopeAttribute}")
    public String setScopeAttribute(String scopeAttribute) {
        return URL_IOT_SCOPE_ATTRIBUTE = scopeAttribute;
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

    @Value("${iot.url.deviceByName}")
    public String setDeviceByName(String deviceByName) {
        return URL_IOT_DEVICE_BY_NAME = deviceByName;
    }


    @Value("${iot.url.otaPackages}")
    public String setOtaPackages(String otaPackages) {
        return URL_IOT_ota_otaPackages = otaPackages;
    }

    @Value("${iot.url.credentials}")
    public String setCredentials(String credentials) {
        return URL_IOT_ota_credentials = credentials;
    }

    @Value("${iot.url.updateOta}")
    public String setUpdateOta(String updateOta) {
        return URL_IOT_ota_updateOta = updateOta;
    }
}
