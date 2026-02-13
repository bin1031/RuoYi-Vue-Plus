package com.pcloud.booksflow.form.api.dto;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 表单定义DTO
 */
@Getter
@Setter
@Api("表单模板数据传输对象")
public class FormTemplateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 表单ID
     */
    @NotNull
    @ApiModelProperty(value = "表单ID", required = true, example = "1001")
    private Long formId;

    /**
     * 表单项列表
     */
    @NotEmpty(message = "表单项列表不能为空")
    @Valid
    @ApiModelProperty(value = "表单项列表", required = true)
    private List<FieldDTO> templateFields;


    /**
     * 表单项DTO
     */
    @Getter
    @Setter
    @ApiModel(description = "表单项数据传输对象")
    public static class FieldDTO implements Serializable {

        private static final long serialVersionUID = 1L;

        /**
         * 编码
         */
        @ApiModelProperty(value = "字段编码")
        @NotNull
        private String code;

        /**
         * 标题
         */
        @ApiModelProperty(value = "字段标题")
        private String title;

        /**
         * show标题
         */
        @ApiModelProperty(value = "显示标题")
        private String showTitle;

        /**
         * 数据库中关联字段
         */
        @ApiModelProperty(value = "数据库关联字段")
        private String dbField;

        /**
         * 类型：group、table、input、inputNumber、radio、rate、switch、select、date、button、checkbox
         */
        @ApiModelProperty(value = "字段控件类型")
        @NotNull(message = "字段控件类型不能为空：group、table、input、inputNumber、radio、rate、switch、select、date、button、checkbox")
        private String type;

        /**
         * 是否必填
         */
        @ApiModelProperty(value = "是否必填", example = "true")
        private Boolean required;

        @ApiModelProperty(value = "是否显示", example = "true")
        private Boolean show;

        @ApiModelProperty(value = "字典code")
        private String dcode;

        @ApiModelProperty(value = "占行数量（0-不占一行，其他-占的行数）")
        private Integer line;

        /**
         * 固定（0不固定，1固定）
         */
        @ApiModelProperty(value = "是否固定字段", example = "false")
        @Deprecated
        private Boolean fixed;

        @ApiModelProperty(value = "格式约束（int、double、str、boolean、date、select(下拉选择)")
        private String fmtConstraint;

        @ApiModelProperty(value = "是否可编辑")
        private Boolean edit;

        @ApiModelProperty(value = "排序", example = "999")
        private Integer sortOrder;

        @ApiModelProperty(value = "级联显示关")
        private String cascadeClose;

        @ApiModelProperty(value = "级联显示开")
        private String cascadeOpen;

        @ApiModelProperty(value = "可编辑按钮禁用")
        private Boolean editDisabled;

        @ApiModelProperty(value = "可编辑按钮禁用提示")
        private String editDisabledMsg;

        @ApiModelProperty(value = "级联显示")
        private String showCascade;

        /**
         * 扩展、暂时没用
         */
        @ApiModelProperty(value = "扩展")
        private ExtDTO ext;

        @ApiModelProperty(value = "子项")
        private List<FieldDTO> children;

    }

    /**
     * 验证规则DTO
     */
    @Getter
    @Setter
    @ApiModel(description = "扩展验证规则数据传输对象")
    public static class ExtDTO implements Serializable {

        private static final long serialVersionUID = 1L;
//        /**
//         * 提示信息
//         */
//        @ApiModelProperty(value = "提示信息")
//        private String hint;
//
//        /**
//         * 正则表达式
//         */
//        @ApiModelProperty(value = "正则表达式验证规则")
//        private String pattern;

        /**
         * true时隐藏分组名称
         */
        @ApiModelProperty(value = "是否隐藏分组名称")
        private Boolean disabledShowTitle;

    }
}
