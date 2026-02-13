package com.pcloud.booksflow.form.api.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 表单字典DTO
 */
@Data
@ApiModel(description = "表单字典DTO")
public class FormDictDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @NotBlank(message = "名称不能为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @NotBlank(message = "编码不能为空")
    @ApiModelProperty(value = "编码", required = true)
    private String code;

    @ApiModelProperty(value = "备注", required = false)
    private String remarks;

}
