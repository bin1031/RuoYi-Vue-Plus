package com.pcloud.booksflow.form.api.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 表单打印配置DTO
 *
 * @author your-name
 */
@Data
@ApiModel(description = "表单打印模板上传")
public class FormPrintConfigUploadDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "表单打印配置ID")
    @NotNull(message = "formId不能为空")
    private Long formId;

    @ApiModelProperty(value = "fileName")
    @NotNull(message = "fileName不能为空")
    private String fileName;

    @ApiModelProperty(value = "fileUrl")
    @NotNull(message = "fileUrl不能为空")
    private String fileUrl;

    @ApiModelProperty(value = "fileSize")
    @NotNull(message = "fileSize不能为空")
    private Integer fileSize;

    @ApiModelProperty(value = "fileType")
    @NotNull(message = "fileType不能为空")
    private String fileType;

}
