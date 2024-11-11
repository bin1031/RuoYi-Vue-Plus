package org.dromara.web.device.iot;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName : DeviceDto
 * @Author : ZZC
 * @Date : 2024/7/26 10:59
 * @Discription : 设备信息 对应接口/api/device/{deviceId}
 **/
@NoArgsConstructor
@Data
public class DeviceDto implements Serializable {

    private Id id;
    private Long createdTime;
    private TenantId tenantId;
    private CustomerId customerId;
    private String name;
    private String type;
    private String label;
    private DeviceProfileId deviceProfileId;
    private DeviceData deviceData;
    private FirmwareId firmwareId;
    private SoftwareId softwareId;
    private AdditionalInfo additionalInfo;

    @NoArgsConstructor
    @Data
    public static class Id {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class TenantId {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class CustomerId {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class DeviceProfileId {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class DeviceData {
        private Configuration configuration;
        private TransportConfiguration transportConfiguration;

        @NoArgsConstructor
        @Data
        public static class Configuration {
            private String type = "DEFAULT";
        }

        @NoArgsConstructor
        @Data
        public static class TransportConfiguration {
            private String type = "MQTT";
        }
    }

    @NoArgsConstructor
    @Data
    public static class FirmwareId {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class SoftwareId {
        private String id;
        private String entityType;
    }

    @NoArgsConstructor
    @Data
    public static class AdditionalInfo {
        private boolean gateway = false;
        private boolean overwriteActivityTime = false;
        private String description = "";
    }
}
