package com.lizhw.tpl.module.docx.api.vo;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class TplConfigExportReq {
    private Long tplId;
    private Map<String, Object> params;
}
