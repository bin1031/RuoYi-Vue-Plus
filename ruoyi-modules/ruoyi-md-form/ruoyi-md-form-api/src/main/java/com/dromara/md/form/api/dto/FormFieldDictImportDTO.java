package com.dromara.md.form.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FormFieldDictImportDTO {

    private String configType;

    private String name;

    private String code;

    private Integer sortOrder;

    private Integer status;

    private String otherFields;

    private List<FormFieldDictImportDTO> children;

}
