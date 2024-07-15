package org.dromara.system.domain.bo;

import org.dromara.system.domain.EqAreaEquipment;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 用户分布设备关联业务对象 eq_area_equipment
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqAreaEquipment.class, reverseConvertGenerate = false)
public class EqAreaEquipmentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 分布位置ID
     */
    @NotNull(message = "分布位置ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long areaId;

    /**
     * 设备ID
     */
    @NotNull(message = "设备ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentId;

    /**
     * 排序
     */
    private Integer sort;
}
