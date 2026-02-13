package com.pcloud.booksflow.form.api.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
public class FormTemplateVO implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    private Long id;
    /**
     * 表单名称
     */
    private Long formId;

    /**
     * 表单名称
     */
    private String formName;

    /**
     * 表单名称
     */
    private Integer version;

    /**
     * 表单项列表
     */
    private List<FieldVO> templateFields;


    /**
     * 表单项VO
     */
    @Getter
    @Setter
    public static class FieldVO implements Serializable {

        private static final long serialVersionUID = 1L;

        private Long id;
        /**
         * 标题
         */
        private Long templateId;

        /**
         * 编码
         */
        private String code;

        /**
         * 父级ID
         */
        private Long parentId;

        /**
         * 标题
         */
        private String title;

        /**
         * show标题
         */
        private String showTitle;

        /**
         * 数据库中关联字段
         */
        private String dbField;

        /**
         * 是否必填
         */
        private Boolean required;

        /**
         * 是否显示
         */
        private Boolean show;

        @ApiModelProperty(value = "字典code")
        private String dcode;

        @ApiModelProperty(value = "占行数量（0-不占一行，1、2、3-占的行数）")
        private Integer line;

        /**
         * 类型
         */
        private String type;
        /**
         * 固定（0不固定，1固定）
         */
        private Boolean fixed;

        @ApiModelProperty(value = "格式约束")
        private String fmtConstraint;

        @ApiModelProperty(value = "是否可编辑")
        private Boolean edit;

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
         * 验证规则
         */
        private ExtVO ext;

        /**
         * 子项
         */
        private List<FieldVO> children;

    }

    /**
     * 验证规则VO
     */
    @Getter
    @Setter
    public static class ExtVO implements Serializable {

        private static final long serialVersionUID = 1L;
//
//        /**
//         * 提示信息
//         */
//        private String hint;
//
//        /**
//         * 正则表达式
//         */
//        private String pattern;

        @ApiModelProperty(value = "是否隐藏分组名称")
        private Boolean disabledShowTitle;
    }

}
