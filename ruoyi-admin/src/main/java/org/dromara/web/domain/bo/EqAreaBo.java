package org.dromara.web.domain.bo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.dromara.web.domain.EqArea;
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
 * @author zzc
 * @date 2024-07-19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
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
     * 分布名称
     */
    @NotBlank(message = "分布名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaName;

    /**
     * 位置描述
     */
//    @NotBlank(message = "位置描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;

    public EqAreaBo(Long userId) {
        this.userId = userId;
    }
}
