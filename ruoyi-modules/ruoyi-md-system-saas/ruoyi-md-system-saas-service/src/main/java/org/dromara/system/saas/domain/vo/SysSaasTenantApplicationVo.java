package org.dromara.system.saas.domain.vo;

import org.dromara.system.saas.domain.SysSaasTenantApplication;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 租户和应用关联视图对象 sys_saas_tenant_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysSaasTenantApplication.class)
public class SysSaasTenantApplicationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @ExcelProperty(value = "应用ID")
    private Long tenantId;

    /**
     * 应用ID
     */
    @ExcelProperty(value = "应用ID")
    private Long applicationId;


}
