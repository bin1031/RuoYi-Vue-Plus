package com.lizhw.tpl.module.docx.model;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import org.dromara.common.tenant.core.TenantEntity;

import java.time.LocalDateTime;

/**
 * 模板配置实体
 */
@Getter
@Setter
@TableName("tpl_config")
public class TplConfig extends TenantEntity {

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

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

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /**
     * 状态
     */
    private Boolean deleted;

}
