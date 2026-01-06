package com.lizhw.tpl.module.docx.model;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 模板配置实体
 */
@Getter
@Setter
@TableName("tpl_config")
public class TplConfig {

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 模板名称
     */
    private String tplName;
    /**
     * 模板名称
     */
    private String tplUploadName;

    /**
     * 模板路径
     */
    private String tplUrl;

    private Date createTime;

    private Date updateTime;
    /**
     * 状态
     */
    private Boolean deleted;

}
