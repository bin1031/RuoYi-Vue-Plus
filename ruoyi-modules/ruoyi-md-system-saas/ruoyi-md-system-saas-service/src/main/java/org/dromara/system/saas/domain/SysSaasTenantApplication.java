package org.dromara.system.saas.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 租户和应用关联对象 sys_saas_tenant_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@TableName("sys_saas_tenant_application")
public class SysSaasTenantApplication implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户id
     */
    @TableId(value = "tenant_id")
    private Long tenantId;

    /**
     * 应用ID
     */
    private Long applicationId;


}
