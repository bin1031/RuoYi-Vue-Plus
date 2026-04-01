package org.dromara.md.h5.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Schema(title = "H5表单提交对象")
public class H5FormSubmissionDTO {
    @Schema(title = "主键ID")
    private Long id;

    @Schema(title = "项目ID")
    private Long projectId;

    @Schema(title = "模板表单ID")
    private Long templetFormId;

    @Schema(title = "表单ID")
    private Long formId;

    @Schema(title = "表单数据")
    private Map<String, Object> formData;

    @Schema(title = "IP地址")
    private String ipAddress;

    @Schema(title = "用户代理")
    private String userAgent;

    @Schema(title = "创建时间")
    private LocalDateTime createTime;

    @Schema(title = "更新时间")
    private LocalDateTime updateTime;

    @Schema(title = "表单名称")
    private String name;

    @Schema(title = "模板ID")
    private Long templetId;

    @Schema(title = "内容表单ID")
    private String contentFormId;

    @Schema(title = "认证信息")
    private Map<String, Object> auth;

    @Schema(title = "扩展信息")
    private Map<String, Object> extendsInfo;

    @Schema(title = "字段信息")
    private Map<String, String> fields;

    @Schema(title = "是否删除")
    private Integer deleted;
}
