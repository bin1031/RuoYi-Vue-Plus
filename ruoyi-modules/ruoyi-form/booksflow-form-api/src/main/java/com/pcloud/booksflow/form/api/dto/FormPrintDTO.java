package com.pcloud.booksflow.form.api.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Map;

/**
 * 表单打印配置DTO
 *
 * @author your-name
 */
@Data
@ApiModel(description = "表单打印模板上传")
public class FormPrintDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "表单ID")
    private Long formId;

    @ApiModelProperty(value = "表单code")
    private String formCode;

    @ApiModelProperty(value = "表单ID")
    @NotEmpty(message = "数据")
    private Map<String, Object> data;

}
