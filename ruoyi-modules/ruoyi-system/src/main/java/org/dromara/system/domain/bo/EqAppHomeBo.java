package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.EqEquipment;

import java.io.Serializable;

/**
 * @ClassName : EqAppHomeBo
 * @Author : ZZC
 * @Date : 2024/7/16 23:01
 * @Description :
 **/
@Data
public class EqAppHomeBo  extends BaseEntity{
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
     * 设备名称
     */
    private String equipmentName;
    /**
     * 1.关门 2.停止 3.开门 4.半开门 5.灯光倒计时设置 6.开灯 7 关灯 8.灯光倒计时重置 9对码 10.清码
     */
    private int operateType;
    /**
     * 半开门百分比 插入int类型值
     */
    private int openPercent;
}

