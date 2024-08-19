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
public class DeviceServerMsgDto implements Serializable {
    private Boolean lineStatus;
}

