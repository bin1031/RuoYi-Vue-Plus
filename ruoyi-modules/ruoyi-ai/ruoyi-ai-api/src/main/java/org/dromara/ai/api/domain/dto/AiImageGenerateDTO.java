package org.dromara.ai.api.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * AI图片生成DTO
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@Schema(description = "AI图片生成请求")
public class AiImageGenerateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "图片描述不能为空")
    @Size(max = 1000, message = "图片描述不能超过1000字符")
    @Schema(description = "图片生成描述", requiredMode = Schema.RequiredMode.REQUIRED, example = "一只可爱的猫咪在草地上玩耍")
    private String prompt;

    @NotNull(message = "图片宽度不能为空")
    @Min(value = 64, message = "图片宽度不能小于64")
    @Max(value = 2048, message = "图片宽度不能超过2048")
    @Schema(description = "图片宽度", requiredMode = Schema.RequiredMode.REQUIRED, example = "750")
    private Integer width;

    @NotNull(message = "图片高度不能为空")
    @Min(value = 64, message = "图片高度不能小于64")
    @Max(value = 2048, message = "图片高度不能超过2048")
    @Schema(description = "图片高度", requiredMode = Schema.RequiredMode.REQUIRED, example = "1440")
    private Integer height;

    @Schema(description = "负面描述（不希望在图片中出现的内容）", example = "模糊,低质量")
    private String negativePrompt;

    @Min(value = 1, message = "生成步数不能小于1")
    @Max(value = 100, message = "生成步数不能超过100")
    @Schema(description = "生成步数（数值越大质量越高，速度越慢）", example = "20")
    private Integer steps = 20;

    @DecimalMin(value = "0.1", message = "CFG值不能小于0.1")
    @DecimalMax(value = "30.0", message = "CFG值不能超过30.0")
    @Schema(description = "CFG值（提示词引导系数）", example = "7.5")
    private Double cfgScale = 7.5;

    @Min(value = 1, message = "采样器种子值不能小于1")
    @Max(value = 4294967295L, message = "采样器种子值不能超过4294967295")
    @Schema(description = "采样器种子值（固定种子可复现相同图片）")
    private Long seed;

    @Schema(description = "采样器名称", example = "DPM++ 2M Karras")
    private String sampler;

    @Schema(description = "生成模式：LOCAL(本地模型)/CLOUD(云服务)", example = "LOCAL")
    private String generateMode = "LOCAL";

    @Schema(description = "模型名称（本地模式时使用）", example = "stable-diffusion-v1-5")
    private String modelName;

    @Schema(description = "扩展参数")
    private Map<String, Object> extendParams;
}
