package org.dromara.system.tenant.domain.vo;

import org.dromara.system.tenant.domain.SysTenantApplication;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 租户和应用关联视图对象 sys_tenant_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysTenantApplication.class)
public class SysTenantApplicationVo implements Serializable {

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
