package com.luban.api.mongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

/**
 * 表单数据实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
@Document(collection = "h5_form_data")
public class FormData {

    /**
     * 主键ID
     */
    @Id
    private Long id;

    /**
     * 提交记录ID（对应MySQL中FormSubmission的ID）
     */
    private Long submissionId;

    /**
     * 模板表单ID（对应H5Project的ID）
     */
    private Long templateFormId;

    /**
     * 表单ID（实例ID）
     */
    private String formId;

    /**
     * 表单数据（key为formItem的prop，value为用户填写的内容）
     */
    private Map<String, Object> formData;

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