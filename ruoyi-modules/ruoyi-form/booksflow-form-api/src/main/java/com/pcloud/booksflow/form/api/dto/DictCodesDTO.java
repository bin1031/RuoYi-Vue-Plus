package com.pcloud.booksflow.form.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
public class DictCodesDTO {
    private String configType;
    private Set<String> codes;
}
