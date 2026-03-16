package org.dromara.ai.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * AI生成状态枚举
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Getter
@AllArgsConstructor
public enum AiImageStatus {

    PENDING("PENDING", "待处理"),
    PROCESSING("PROCESSING", "处理中"),
    SUCCESS("SUCCESS", "成功"),
    FAIL("FAIL", "失败"),
    TIMEOUT("TIMEOUT", "超时");

    private final String code;
    private final String description;

    public static AiImageStatus getByCode(String code) {
        for (AiImageStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return PENDING;
    }
}
