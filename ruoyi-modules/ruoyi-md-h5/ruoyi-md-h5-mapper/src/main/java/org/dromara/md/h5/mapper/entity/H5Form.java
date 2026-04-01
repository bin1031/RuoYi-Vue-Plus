package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_form")
@Schema(title = "H5表单定义")
public class H5Form implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("name")
    private String name;

    @TableField("templet_id")
    private Long templetId;

    @TableField("content_form_id")
    private String contentFormId;

    @TableField("form_id")
    private String formId;

    @TableField("auth")
    private String auth;

    @TableField("extends")
    private String extendsInfo;

    @TableField("fields")
    private String fields;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("created_by")
    private Long createdBy;
}
