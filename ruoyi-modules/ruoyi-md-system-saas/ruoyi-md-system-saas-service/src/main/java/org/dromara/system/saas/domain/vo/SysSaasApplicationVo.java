package org.dromara.system.saas.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.saas.domain.SysSaasApplication;

import java.io.Serial;
import java.io.Serializable;


/**
 * 应用视图对象 sys_saas_application
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysSaasApplication.class)
public class SysSaasApplicationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long applicationId;

    /**
     * 应用名称
     */
    @ExcelProperty(value = "应用名称")
    private String applicationName;

    /**
     * 应用code
     */
    @ExcelProperty(value = "应用code")
    private String applicationCode;


}
