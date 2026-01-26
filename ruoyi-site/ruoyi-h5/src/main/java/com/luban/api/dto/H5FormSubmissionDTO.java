package com.luban.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * H5表单提交数据传输对象
 *
 * @author your-name
 */
@Data
@Schema(title = "H5表单提交对象")
public class H5FormSubmissionDTO {
    /**
     * 项目ID
     */
    @Schema(title = "项目ID")
    private Long projectId;
    /**
     * 模板表单ID
     */
    @Schema(title = "模板表单ID")
    private Long templetFormId;

    /**
     * 表单ID
     */
    @Schema(title = "表单ID")
    private String formId;

    /**
     * 表单数据
     */
    @Schema(title = "表单数据")
    private Map<String, Object> formData;



    /**
     * IP地址
     */
    @Schema(title = "IP地址")
    private String ipAddress;

    /**
     * 用户代理
     */
    @Schema(title = "用户代理")
    private String userAgent;
}
