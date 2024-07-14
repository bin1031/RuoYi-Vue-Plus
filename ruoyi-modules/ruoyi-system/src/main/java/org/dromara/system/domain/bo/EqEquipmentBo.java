package org.dromara.system.domain.bo;

import org.dromara.system.domain.EqEquipment;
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
 * 设备信息业务对象 eq_equipment
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqEquipment.class, reverseConvertGenerate = false)
public class EqEquipmentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long equipmentId;

    /**
     * 设备类型(0 卷帘门)
     */
    @NotNull(message = "设备类型(0 卷帘门)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer type;

    /**
     * 绑定账号，即登录账号
     */
    @NotBlank(message = "绑定账号，即登录账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userName;

    /**
     * 绑定人，即登录账号昵称
     */
    @NotBlank(message = "绑定人，即登录账号昵称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nickName;

    /**
     * 设备编码，唯一
     */
    @NotBlank(message = "设备编码，唯一不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentCode;

    /**
     * 设备状态（1:开门停止 2:关门停止 3:开门故障停止 4:关门故障停止 5:开门故障反弹 6:关门故障反弹 ）
     */
    @NotNull(message = "设备状态（1:开门停止 2:关门停止 3:开门故障停止 4:关门故障停止 5:开门故障反弹 6:关门故障反弹 ）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer status;

    /**
     * 离线状态
     */
    @NotNull(message = "离线状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer lineStatus;

    /**
     * 绑定时间
     */
    @NotNull(message = "绑定时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date bindTime;

    /**
     * 操作次数
     */
    @NotNull(message = "操作次数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long operationCount;


}
