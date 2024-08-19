package org.dromara.web.device.iot;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName : DeviceByDeviceName
 * @Author : ZZC
 * @Date : 2024/8/20 0:26
 * @Description : 根据设备名称查询的信息 /api/tenant/devices
 **/
@NoArgsConstructor
@Data
public class DeviceByDeviceName {


    private IdDTO id;
    private Long createdTime;
    private AdditionalInfoDTO additionalInfo;
    private TenantIdDTO tenantId;
    private CustomerIdDTO customerId;
    private String name;
    private String type;
    private String label;
    private DeviceProfileIdDTO deviceProfileId;
    private DeviceDataDTO deviceData;
    private FirmwareIdDTO firmwareId;
    private Object softwareId;

    @NoArgsConstructor
    @Data
    public static class IdDTO {
        private String entityType;
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class AdditionalInfoDTO {
        private Boolean gateway;
        private Boolean overwriteActivityTime;
        private String description;
    }

    @NoArgsConstructor
    @Data
    public static class TenantIdDTO {
        private String entityType;
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class CustomerIdDTO {
        private String entityType;
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class DeviceProfileIdDTO {
        private String entityType;
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class DeviceDataDTO {
        private ConfigurationDTO configuration;
        private TransportConfigurationDTO transportConfiguration;

        @NoArgsConstructor
        @Data
        public static class ConfigurationDTO {
            private String type;
        }

        @NoArgsConstructor
        @Data
        public static class TransportConfigurationDTO {
            private String type;
        }
    }

    @NoArgsConstructor
    @Data
    public static class FirmwareIdDTO {
        private String entityType;
        private String id;
    }
}
