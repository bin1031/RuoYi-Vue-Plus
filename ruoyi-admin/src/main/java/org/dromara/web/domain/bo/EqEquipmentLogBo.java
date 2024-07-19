package org.dromara.web.domain.bo;

import org.dromara.web.domain.EqEquipmentLog;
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
 * @author zzc
 * @date 2024-07-19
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
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 设备ID
     */
    @NotNull(message = "设备ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentId;

    /**
     * 设备编码
     */
    @NotBlank(message = "设备编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentCode;

    /**
     * 状态
     */
    @NotNull(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer status;

    /**
     * 故障状态
     */
    @NotNull(message = "故障状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer faultStatus;

    /**
     * 离线状态
     */
    @NotNull(message = "离线状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer lineStatus;

    /**
     * 年月日
     */
    @NotNull(message = "年月日不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date createdYearDay;

    /**
     * 时分秒
     */
    @NotNull(message = "时分秒不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date createdHourSecond;

    /**
     * 星期几
     */
    @NotNull(message = "星期几不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer dayOfWeek;


}
