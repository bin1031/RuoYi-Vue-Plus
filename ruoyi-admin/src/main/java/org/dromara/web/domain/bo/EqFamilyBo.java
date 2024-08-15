package org.dromara.web.domain.bo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.dromara.web.domain.EqFamily;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 我的家庭业务对象 eq_family
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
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

    public EqFamilyBo(Long userId) {
        this.userId = userId;
    }
}
