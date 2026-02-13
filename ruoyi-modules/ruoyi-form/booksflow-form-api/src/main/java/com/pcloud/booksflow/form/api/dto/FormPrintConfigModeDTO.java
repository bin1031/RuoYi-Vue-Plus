package com.pcloud.booksflow.form.api.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 表单打印配置DTO
 *
 * @author your-name
 */
@Data
@ApiModel(description = "表单打印配置DTO")
public class FormPrintConfigModeDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    
    /**
     *   主键ID
     */
    @ApiModelProperty(value = "formId")
    @NotNull
    private Long formId;

    @ApiModelProperty(value = "打印配置模式（1、默认模式；2、模板打印模式）")
    @NotNull
    private Integer mode;

}