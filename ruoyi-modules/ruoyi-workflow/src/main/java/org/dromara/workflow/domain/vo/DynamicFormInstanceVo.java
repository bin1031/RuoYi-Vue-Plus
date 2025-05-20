package org.dromara.workflow.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.workflow.domain.DynamicFormInstance;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 表单实例视图对象 dynamic_form_instance
 *
 * @author Yann
 * @date 2025-05-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DynamicFormInstance.class)
public class DynamicFormInstanceVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 表单定义ID
     */
    @ExcelProperty(value = "表单定义ID")
    private Long definitionId;
    /**
     * 表单名称
     */
    private String formName;

    /**
     * 表单定义KEY
     */
    @ExcelProperty(value = "表单定义KEY")
    private String formKey;
    /**
     * 表单结构
     */
    @ExcelProperty(value = "表单结构")
    private String formSchema;

    /**
     * 表单数据
     */
    @ExcelProperty(value = "表单数据")
    private String formData;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "wf_business_status")
    private String status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 创建人
     */
    private Long createBy;
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "createBy")
    private String createName;

    /**
     * 创建时间
     */
    private Date createTime;
}
