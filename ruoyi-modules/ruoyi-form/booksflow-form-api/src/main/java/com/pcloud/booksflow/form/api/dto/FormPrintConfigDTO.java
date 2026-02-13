package com.pcloud.booksflow.form.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 表单打印配置DTO
 *
 * @author your-name
 */
@Data
@ApiModel(description = "表单打印配置DTO")
public class FormPrintConfigDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *   关联的表单ID
     */
    @ApiModelProperty(value = "关联的表单ID")
    @NotNull(message = "关联的表单ID不能为空")
    private Long formId;

    /**
     *   主标题
     */
    @ApiModelProperty(value = "主标题")
    @NotBlank(message = "主标题不能为空")
    private String mainTitle;

    /**
     *   副标题
     */
    @ApiModelProperty(value = "副标题")
    private String subTitle;

    /**
     *   显示格式：简洁、标准、完整
     */
    @ApiModelProperty(value = "显示格式：简洁、标准、完整")
    private String displayFormat;

    /**
     *   单据编号前缀（如CG-）
     */
    @ApiModelProperty(value = "单据编号前缀（如CG-）")
    private String documentNoPrefix;

    /**
     *   是否显示单据编号
     */
    @ApiModelProperty(value = "是否显示单据编号")
    private Boolean showDocumentNo;

    /**
     *   打印日期格式
     */
    @ApiModelProperty(value = "打印日期格式")
    private String printDateFormat;

    /**
     *   是否显示打印日期
     */
    @ApiModelProperty(value = "是否显示打印日期")
    private Boolean showPrintDate;

    /**
     *   是否显示页码
     */
    @ApiModelProperty(value = "是否显示页码")
    private Boolean showPageNumber;

    /**
     *   列宽模式：固定宽度或自适应
     */
    @ApiModelProperty(value = "列宽模式：固定宽度或自适应")
    private String columnWidthMode;

    /**
     *   表格样式：有边框或无边框
     */
    @ApiModelProperty(value = "表格样式：有边框或无边框")
    private String tableStyle;

    /**
     *   数据行高
     */
    @ApiModelProperty(value = "数据行高")
    private String rowHeight;

    @ApiModelProperty(value = "打印配置模式（1、默认模式；2、模板打印模式）")
    private Integer mode;

    /**
     *   打印字段
     */
    @ApiModelProperty(value = "打印字段")
    private List<PrintField> printFields;

    /**
     *   扩展属性(JSON格式)
     */
    @ApiModelProperty(value = "扩展属性(JSON格式)")
    private String ext;

    @Getter
    @Setter
    public static class PrintField {
        private String code;
        private String showTitle;
        private Integer order;
        private Boolean line;
        private Boolean print;
    }

}
