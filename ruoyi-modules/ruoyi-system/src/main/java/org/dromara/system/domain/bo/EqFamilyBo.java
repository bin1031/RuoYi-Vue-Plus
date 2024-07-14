package org.dromara.system.domain.bo;

import org.dromara.system.domain.EqFamily;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 【请填写功能名称】业务对象 eq_family
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqFamily.class, reverseConvertGenerate = false)
public class EqFamilyBo extends BaseEntity {

    /**
     * 家庭id
     */
    @NotNull(message = "家庭id不能为空", groups = { EditGroup.class })
    private Long familyId;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 家庭名称
     */
    @NotBlank(message = "家庭名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String familyName;


}
