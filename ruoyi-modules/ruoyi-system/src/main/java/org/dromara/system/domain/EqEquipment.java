package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 设备信息对象 eq_equipment
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_equipment")
public class EqEquipment extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "equipment_id")
    private Long equipmentId;

    /**
     * 设备类型(0 卷帘门)
     */
    private Integer type;

    /**
     * 绑定账号，即登录账号
     */
    private String userName;

    /**
     * 绑定人，即登录账号昵称
     */
    private String nickName;

    /**
     * 设备编码，唯一
     */
    private String equipmentCode;

    /**
     * 设备状态（1:开门停止 2:关门停止 3:开门故障停止 4:关门故障停止 5:开门故障反弹 6:关门故障反弹 ）
     */
    private Integer status;

    /**
     * 离线状态
     */
    private Integer lineStatus;

    /**
     * 绑定时间
     */
    private Date bindTime;

    /**
     * 操作次数
     */
    private Long operationCount;


}
