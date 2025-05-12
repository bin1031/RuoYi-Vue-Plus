package org.dromara.workflow.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 表单实例对象 dynamic_form_instance
 *
 * @author Yann
 * @date 2025-05-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dynamic_form_instance")
public class DynamicFormInstance extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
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
