package org.dromara.system.saas.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.saas.domain.SysSaasApplication;

/**
 * 应用业务对象 sys_saas_application
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysSaasApplication.class, reverseConvertGenerate = false)
public class SysSaasApplicationBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long applicationId;

    /**
     * 应用名称
     */
    @NotBlank(message = "应用名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String applicationName;

    /**
     * 应用code
     */
    @NotBlank(message = "应用code不能为空", groups = { AddGroup.class, EditGroup.class })
    private String applicationCode;


}
