package org.dromara.web.domain.bo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.dromara.web.domain.EqEquipment;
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
 * @author zzc
 * @date 2024-07-19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqEquipment.class, reverseConvertGenerate = false)
public class EqEquipmentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long equipmentId;

    /**
     * 分布id
     */
    @NotNull(message = "分布id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long areaId;

    /**
     * 设备类型
     */
    @NotNull(message = "设备类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer type;

    @NotNull(message = "设备所属用户id", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 登录账号
     */
    @NotBlank(message = "登录账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userName;

    /**
     * 账号昵称
     */
    @NotBlank(message = "账号昵称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nickName;

    /**
     * 设备编码
     */
    @NotBlank(message = "设备编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentCode;

    /**
     * 设备名称
     */
    @NotBlank(message = "设备名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentName;

    /**
     * 设备状态
     */
    @NotNull(message = "设备运行状态不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 绑定时间
     */
    @NotNull(message = "绑定时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date bindTime;

    /**
     * 操作次数
     */
    @NotNull(message = "操作次数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long operationCount;

    /**
     * 排序
     */
    @NotNull(message = "排序", groups = { AddGroup.class, EditGroup.class })
    private Integer orderNum;


    public EqEquipmentBo(Long userId) {
        this.userId = userId;
    }
}
