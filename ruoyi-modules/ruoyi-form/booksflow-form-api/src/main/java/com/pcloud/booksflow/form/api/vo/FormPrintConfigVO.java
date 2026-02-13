package com.pcloud.booksflow.form.api.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class FormPrintConfigVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long formId;

    private String mainTitle;

    private String subTitle;

    private String displayFormat;

    private String documentNoPrefix;

    private Boolean showDocumentNo;

    private String printDateFormat;

    private Boolean showPrintDate;

    private Boolean showPageNumber;

    private String columnWidthMode;

    private String tableStyle;

    private String rowHeight;

    @ApiModelProperty(value = "打印配置模式（1、默认模式；2、模板打印模式）")
    private Integer mode;

    @ApiModelProperty(value = "fileName")
    private String fileName;
    @ApiModelProperty(value = "fileUrl")
    private String fileUrl;
    @ApiModelProperty(value = "fileSize")
    private Integer fileSize;
    @ApiModelProperty(value = "fileType")
    private String fileType;

    @ApiModelProperty(value = "fileUrlAi")
    private String fileUrlAi;

    @ApiModelProperty(value = "fileWpsId")
    private String fileWpsId;

    private Long createdBy;

    private Long updatedBy;

    private String printFields;

    private String ext;

}