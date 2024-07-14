package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 设备状态日志对象 eq_equipment_log
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_equipment_log")
public class EqEquipmentLog extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "log_id")
    private Long logId;

    /**
     * 设备ID
     */
    private Long equipmentId;

    /**
     * 创建时间（年月日时分秒）
     */
    private Date createdDatetime;

    /**
     * 创建年月日
     */
    private Date createdYearDay;

    /**
     * 创建时分秒
     */
    private Date createdHourSecond;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 星期几
     */
    private Integer dayOfWeek;


}
