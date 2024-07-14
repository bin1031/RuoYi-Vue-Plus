package org.dromara.system.domain.bo;

import org.dromara.system.domain.EqEquipmentLog;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 设备状态日志业务对象 eq_equipment_log
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqEquipmentLog.class, reverseConvertGenerate = false)
public class EqEquipmentLogBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long logId;

    /**
     * 设备ID
     */
    @NotNull(message = "设备ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentId;

    /**
     * 创建时间（年月日时分秒）
     */
    @NotNull(message = "创建时间（年月日时分秒）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date createdDatetime;

    /**
     * 创建年月日
     */
    @NotNull(message = "创建年月日不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date createdYearDay;

    /**
     * 创建时分秒
     */
    @NotNull(message = "创建时分秒不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date createdHourSecond;

    /**
     * 状态
     */
    @NotNull(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer status;

    /**
     * 星期几
     */
    @NotNull(message = "星期几不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer dayOfWeek;


}
