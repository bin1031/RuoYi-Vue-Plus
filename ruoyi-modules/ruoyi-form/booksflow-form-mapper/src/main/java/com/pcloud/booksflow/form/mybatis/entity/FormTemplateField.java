package com.pcloud.booksflow.form.mybatis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@TableName("form_template_field")
public class FormTemplateField implements Serializable {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 编码
     */
    private String code;

    /**
     * 父ID
     */
    private Long parentId;

    /**
     * 标题
     */
    private String title;

    /**
     * 显示标题
     */
    private String showTitle;

    /**
     * 数据库字段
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

    /**
     * 字典编码
     */
    private String dcode;

    /**
     * 占行数量
     */
    private Integer line;

    /**
     * 字段类型
     */
    private String type;

    /**
     * 是否固定
     */
    private Boolean fixed;

    /**
     * 格式约束
     */
    private String fmtConstraint;

    /**
     * 是否可编辑
     */
    private Boolean edit;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 级联关闭
     */
    private String cascadeClose;

    /**
     * 级联开启
     */
    private String cascadeOpen;

    /**
     * 编辑禁用提示
     */
    private String editDisabledMsg;

    /**
     * 编辑是否禁用
     */
    private Boolean editDisabled;

    /**
     * 显示级联
     */
    private String showCascade;

    /**
     * 创建人
     */
    private Long createdBy;

    /**
     * 更新人
     */
    private Long updatedBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 扩展属性
     */
    private String ext;

    private static final long serialVersionUID = 1L;
}
