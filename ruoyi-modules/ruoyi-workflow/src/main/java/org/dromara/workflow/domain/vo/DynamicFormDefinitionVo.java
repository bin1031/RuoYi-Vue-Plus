package org.dromara.workflow.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.workflow.domain.DynamicFormDefinition;

import java.io.Serial;
import java.io.Serializable;



/**
 * 表单定义视图对象 dynamic_form_definition
 *
 * @author Yann
 * @date 2025-05-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DynamicFormDefinition.class)
public class DynamicFormDefinitionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 表单标识
     */
    @ExcelProperty(value = "表单标识")
    private String formKey;

    /**
     * 表单名称
     */
    @ExcelProperty(value = "表单名称")
    private String formName;

    /**
     * 版本号
     */
    @ExcelProperty(value = "版本号")
    private Long version;

    /**
     * 表单结构
     */
    @ExcelProperty(value = "表单结构")
    private String formSchema;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "wf_form_definition_status")
    private String status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
