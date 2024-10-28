package org.dromara.web.device.iot;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName : DeviceMsgDto
 * @Author : ZZC
 * @Date : 2024/7/25 0:44
 * @Description : 设备信息
 **/
@Data
public class DeviceClientMsgDto implements Serializable {
    /**
     * 设备类型
     */
    private String equipmentType;

    /**
     * 序列号
     */
    private String serializableNum;

    /**
     * 模组版本
     */
    private String modelVersion;

    /**
     * MCU版本
     */
    private String mcuVersion;
    /**
     * wifi名称
     */
    private String wifiName;
}

