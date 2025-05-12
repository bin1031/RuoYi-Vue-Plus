package org.dromara.workflow.domain.bo;

import org.dromara.workflow.domain.DynamicFormInstance;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 表单实例业务对象 dynamic_form_instance
 *
 * @author Yann
 * @date 2025-05-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DynamicFormInstance.class, reverseConvertGenerate = false)
public class DynamicFormInstanceBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 表单定义ID
     */
    private Long definitionId;

    /**
     * 表单定义KEY
     */
    private String formKey;

    /**
     * 表单结构
     */
    private String formSchema;

    /**
     * 表单数据
     */
    private String formData;

    /**
     * 状态
     */
    private String status;

    /**
     * 备注
     */
    private String remark;


}
