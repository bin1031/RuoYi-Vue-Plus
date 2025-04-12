package org.dromara.web.domain.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName : EqDeviceCmdBo
 * @Author : ZZC
 * @Date : 2024/7/25 10:25
 * @Discription : 设备控制
 **/
@Data
public class EqDeviceCmdBo implements Serializable {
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
     * 操作类型
     * 1.开门
     * 2.半开门
     * 3.门体停止
     * 4.关门
     * 5.门体运行状态循环切换
     * 6.灯光倒计时重置
     * 7.开灯
     * 8.关灯
     * 9对码
     * 10.清码
     * 11.遥控器退出对码
     * 20.支持单独修改wifi
     */
    private int operateType;
    /**
     * 插入int类型值 暂时无用
     */
    private Integer operateValue;
}
