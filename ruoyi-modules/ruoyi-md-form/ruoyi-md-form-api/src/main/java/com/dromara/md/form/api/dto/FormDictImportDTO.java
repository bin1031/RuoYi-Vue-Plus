package com.dromara.md.form.api.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用的表单字典VO
 */
@Data
@ApiModel(description = "表单字典导入DTO")
public class FormDictImportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "备注")
    private String remarks;

    @ApiModelProperty(value = "字典项列表")
    private List<FormFieldDictImportDTO> items;

}
