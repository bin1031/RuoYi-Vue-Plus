package org.dromara.ai.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * AI生成模式枚举
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Getter
@AllArgsConstructor
public enum AiGenerateMode {

    LOCAL("LOCAL", "本地模型"),
    CLOUD("CLOUD", "云服务");

    private final String code;
    private final String description;

    public static AiGenerateMode getByCode(String code) {
        for (AiGenerateMode mode : values()) {
            if (mode.getCode().equals(code)) {
                return mode;
            }
        }
        return LOCAL;
    }
}
