package org.dromara.web.device.iot;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName : DeviceCredentials
 * @Author : ZZC
 * @Date : 2024/10/23 1:19
 * @Description :
 **/
@NoArgsConstructor
@Data
public class DeviceCredentials implements Serializable {

    private IdDTO id;
    private Long createdTime;
    private DeviceIdDTO deviceId;
    private String credentialsType;
    private String credentialsId;
    private Object credentialsValue;

    @NoArgsConstructor
    @Data
    public static class IdDTO {
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class DeviceIdDTO {
        private String entityType;
        private String id;
    }
}
