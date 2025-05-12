package org.dromara.workflow.domain.bo;

import org.dromara.workflow.domain.DynamicFormDefinition;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 表单定义业务对象 dynamic_form_definition
 *
 * @author Yann
 * @date 2025-05-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DynamicFormDefinition.class, reverseConvertGenerate = false)
public class DynamicFormDefinitionBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 表单标识
     */
    @NotBlank(message = "表单标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private String formKey;

    /**
     * 表单名称
     */
    @NotBlank(message = "表单名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String formName;

    /**
     * 版本号
     */
    private Long version;

    /**
     * 表单结构
     */
    private String formSchema;

    /**
     * 状态
     */
    private String status;

    /**
     * 备注
     */
    private String remark;


}
