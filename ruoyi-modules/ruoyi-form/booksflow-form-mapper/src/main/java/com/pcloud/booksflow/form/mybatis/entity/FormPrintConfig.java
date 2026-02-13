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
@TableName("form_print_config")
public class FormPrintConfig implements Serializable {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联的表单ID
     */
    private Long formId;

    /**
     * 主标题
     */
    private String mainTitle;

    /**
     * 副标题
     */
    private String subTitle;

    /**
     * 显示格式：简洁、标准、完整
     */
    private String displayFormat;

    /**
     * 单据编号前缀
     */
    private String documentNoPrefix;

    /**
     * 是否显示单据编号
     */
    private Boolean showDocumentNo;

    /**
     * 打印日期格式
     */
    private String printDateFormat;

    /**
     * 是否显示打印日期
     */
    private Boolean showPrintDate;

    /**
     * 是否显示页码
     */
    private Boolean showPageNumber;

    /**
     * 列宽模式：固定宽度或自适应
     */
    private String columnWidthMode;

    /**
     * 表格样式：有边框或无边框
     */
    private String tableStyle;

    /**
     * 数据行高
     */
    private String rowHeight;

    /**
     * 模板文件大小
     */
    private Integer fileSize;

    /**
     * 模板文件名
     */
    private String fileName;

    /**
     * 文件类型：doc、excel
     */
    private String fileType;

    /**
     * file_wps_id
     */
    private String fileWpsId;

    /**
     * AI模板文件url
     */
    private String fileUrlAi;

    /**
     * 模板文件url
     */
    private String fileUrl;

    /**
     * 打印配置模式（1、默认模式；2、模板打印模式）
     */
    private Integer mode;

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

    private static final long serialVersionUID = 1L;
}
