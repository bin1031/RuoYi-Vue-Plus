package org.dromara.web.domain;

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
 * @author zzc
 * @date 2024-07-19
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
     * 用户id
     */
    private Long userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 设备ID
     */
    private Long equipmentId;

    /**
     * 设备编码
     */
    private String equipmentCode;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 故障状态
     */
    private Integer faultStatus;

    /**
     * 离线状态
     */
    private Integer lineStatus;

    /**
     * 年月日
     */
    private String createdYearDay;

    /**
     * 时分秒
     */
    private String createdHourSecond;

    /**
     * 星期几
     */
    private Integer dayOfWeek;


}
