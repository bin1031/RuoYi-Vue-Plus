package org.dromara.web.device.iot;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName : DeviceCtlDto
 * @Author : ZZC
 * @Date : 2024/7/25 11:21
 * @Discription : 控制入参
 **/
@NoArgsConstructor
@Data
public class DeviceWifiCtlDto implements Serializable {

    private String method = "setGpio";
    private Params params;
    private Boolean persistent = false;
    private Integer timeout = 5000;

    @NoArgsConstructor
    @Data
    public static class Params {
        private String wifireset;
    }
}
