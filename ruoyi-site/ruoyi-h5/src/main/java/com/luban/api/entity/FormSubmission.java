package com.luban.api.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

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
     * 模板表单ID（对应H5Project的ID）
     */
    private Long templateFormId;

    /**
     * 表单ID（实例ID）
     */
    private String formId;

    /**
     * 提交时间戳
     */
    private Long submitTime;

    /**
     * 提交者IP地址
     */
    private String ipAddress;

    /**
     * 用户代理信息
     */
    private String userAgent;
}
