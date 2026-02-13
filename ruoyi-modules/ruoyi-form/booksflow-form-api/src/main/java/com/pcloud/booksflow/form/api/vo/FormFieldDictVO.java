package com.pcloud.booksflow.form.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class FormFieldDictVO {

    private Long id;

    private String configType;

    private String name;

    private String code;

    private Long parentId;

    private Integer sortOrder;

    private Integer status;

    private Long createdBy;

    private Long updatedBy;

    private Integer deleted;

    private String otherFields;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    private List<FormFieldDictVO> children;

}