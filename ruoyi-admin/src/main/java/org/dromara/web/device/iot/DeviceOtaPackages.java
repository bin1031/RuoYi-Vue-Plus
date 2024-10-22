package org.dromara.web.device.iot;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName : DeviceOtaPackages
 * @Author : ZZC
 * @Date : 2024/10/23 1:09
 * @Description : 设备更新包
 **/
@NoArgsConstructor
@Data
public class DeviceOtaPackages implements Serializable {

    private IdDTO id;
    private Long createdTime;
    private AdditionalInfoDTO additionalInfo;
    private TenantIdDTO tenantId;
    private DeviceProfileIdDTO deviceProfileId;
    private String type;
    private String title;
    private String version;
    private String tag;
    private Object url;
    private Boolean hasData;
    private String fileName;
    private String contentType;
    private String checksumAlgorithm;
    private String checksum;
    private Integer dataSize;

    @NoArgsConstructor
    @Data
    public static class IdDTO {
        private String entityType;
        private String id;
    }

    @NoArgsConstructor
    @Data
    public static class AdditionalInfoDTO {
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
    public static class DeviceProfileIdDTO {
        private String entityType;
        private String id;
    }
}
