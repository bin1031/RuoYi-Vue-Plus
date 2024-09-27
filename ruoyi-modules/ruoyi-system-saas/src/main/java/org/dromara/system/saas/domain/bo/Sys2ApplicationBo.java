package org.dromara.system.saas.domain.bo;

import org.dromara.system.saas.domain.Sys2Application;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应用业务对象 sys_saas_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Sys2Application.class, reverseConvertGenerate = false)
public class Sys2ApplicationBo extends BaseEntity {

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
