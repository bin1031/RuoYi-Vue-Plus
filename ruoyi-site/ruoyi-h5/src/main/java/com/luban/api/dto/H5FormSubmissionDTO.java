package com.luban.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 表单数据传输对象
 *
 * @author your-name
 */
@Data
public class H5FormSubmissionDTO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * H5Project的ID
     */
    private Long projectId;

    /**
     * 提交者IP地址(IPv4为数字存储)
     */
    private Long ipAddress;

    /**
     * 用户代理信息
     */
    private String userAgent;

    /**
     * 表单数据（JSON格式存储）
     */
    private String formData;

    /**
     * 创建时间戳
     */
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    private LocalDateTime updateTime;
}
