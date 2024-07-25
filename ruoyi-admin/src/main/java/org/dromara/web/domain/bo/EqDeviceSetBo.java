package org.dromara.web.domain.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName : EqDeviceCmdBo
 * @Author : ZZC
 * @Date : 2024/7/25 10:25
 * @Discription : 设备设置
 **/
@Data
public class EqDeviceSetBo implements Serializable {
    /**
     * 选取用户ID（家庭主体ID）
     */
    private Long userId;
    /**
     * 分布ID
     */
    private Long areaId;
    /**
     * 设备ID
     */
    private Long equipmentId;
    /**
     * 设备编码
     */
    private String equipmentCode;
    /**
     * 1. 自动关门功能开关
     * 2. 自动关门功能开关
     * 3. 延时自动关门的延时时长   value
     * 4. 运行次数开关
     * 5. 运行次数开关
     * 6. 倒计时设置时间	        value
     * 7. 提醒关门时间设置        value
     * 8.提醒关门功能开关
     * 9.提醒关门功能开关
     * 10.半开门高度设置          value
     * 11.半开门功能开关：关
     * 12.半开门功能开关：开
     * 13.遇阻回弹的阻力设置       value
     * 14.红外感应开关开启
     * 15.红外感应开关关闭
     *
     */
    private int operateType;

    /**
     * 设置值 （见上面有value标识的类型 统一int类型）
     */
    private Integer operateValue;

}
