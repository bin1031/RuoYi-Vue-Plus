package org.dromara.system.domain.bo;

import org.dromara.system.domain.EqArea;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 分布管理业务对象 eq_area
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqArea.class, reverseConvertGenerate = false)
public class EqAreaBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long areaId;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 分布位置名称
     */
    @NotBlank(message = "分布位置名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaName;

    /**
     * 位置描述
     */
    @NotBlank(message = "位置描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;


}
