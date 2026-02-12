package com.luban.api.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 表单提交记录实体类
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_form_submission")
@Schema(title = "表单提交记录")
public class FormSubmission implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * H5Project的ID
     */
    @TableField("project_id")
    private Long projectId;

    /**
     * 模板表单ID
     */
    @TableField("templet_form_id")
    private Long templetFormId;

    /**
     * 表单ID
     */
    @TableField("form_id")
    private String formId;

    /**
     * 提交者IP地址
     */
    @TableField("ip_address")
    private String ipAddress;

    /**
     * 用户代理信息
     */
    @TableField("user_agent")
    private String userAgent;

    /**
     * 表单数据（JSON格式存储）
     */
    @TableField("form_data")
    private String formData;

    /**
     * 创建时间戳
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    @TableField("update_time")
    private LocalDateTime updateTime;

    private Long createdBy;

}
