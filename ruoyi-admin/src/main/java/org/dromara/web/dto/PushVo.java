package org.dromara.web.dto;

import lombok.Data;


@Data
public class PushVo {
    private String  cid;
    private Integer type; //0 是平台  1是企业
    private String  title;
    private String  content;
}










