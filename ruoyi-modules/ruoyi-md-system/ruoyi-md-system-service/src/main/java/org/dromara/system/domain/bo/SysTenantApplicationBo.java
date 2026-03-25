package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysTenantApplication;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 租户和应用关联业务对象 sys_tenant_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysTenantApplication.class, reverseConvertGenerate = false)
public class SysTenantApplicationBo extends BaseEntity {

    @NotNull(message = "租户ID不能为空", groups = {EditGroup.class})
    private Long tenantId;

    /**
     * 应用ID
     */
    @NotNull(message = "应用ID不能为空", groups = {EditGroup.class})
    private Long applicationId;


}
