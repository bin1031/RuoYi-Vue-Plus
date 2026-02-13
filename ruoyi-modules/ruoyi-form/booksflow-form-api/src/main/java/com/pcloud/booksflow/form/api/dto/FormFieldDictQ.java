package com.pcloud.booksflow.form.api.dto;


import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class FormFieldDictQ {
    @ApiModelProperty(value = "是否树形结构")
    private Boolean tree = false;
    @ApiModelProperty(value = "父类id")
    private Long parentId;
    @ApiModelProperty(value = "查询所有状态，true查询所有状态，false|null 查询显示状态的字典项")
    private Boolean allStatus;
    @ApiModelProperty(value = "父类code")
    private String parentCode;
    @ApiModelProperty(value = "父类codes")
    private Set<String> parentCodes;
    @ApiModelProperty(value = "层级")
    private Integer level;
}
