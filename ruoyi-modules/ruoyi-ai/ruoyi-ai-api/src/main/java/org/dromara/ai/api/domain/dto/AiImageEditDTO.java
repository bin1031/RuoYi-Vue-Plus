package org.dromara.ai.api.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.Map;

/**
 * AI图片编辑DTO
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@Schema(description = "AI图片编辑请求")
public class AiImageEditDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "原图片URL不能为空")
    @Schema(description = "原图片URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://oss.example.com/image.jpg")
    private String originalImageUrl;

    @NotBlank(message = "编辑描述不能为空")
    @Size(max = 1000, message = "编辑描述不能超过1000字符")
    @Schema(description = "编辑描述（要修改的内容）", requiredMode = Schema.RequiredMode.REQUIRED, example = "将猫咪的眼睛变成蓝色")
    private String editPrompt;

    @Schema(description = "蒙版图片URL（指定编辑区域，可选）", example = "https://oss.example.com/mask.png")
    private String maskImageUrl;

    @Min(value = 64, message = "编辑区域X坐标不能小于0")
    @Max(value = 2048, message = "编辑区域X坐标不能超过2048")
    @Schema(description = "编辑区域X坐标（左上角）", example = "100")
    private Integer x;

    @Min(value = 64, message = "编辑区域Y坐标不能小于0")
    @Max(value = 2048, message = "编辑区域Y坐标不能超过2048")
    @Schema(description = "编辑区域Y坐标（左上角）", example = "100")
    private Integer y;

    @Min(value = 64, message = "编辑区域宽度不能小于64")
    @Max(value = 2048, message = "编辑区域宽度不能超过2048")
    @Schema(description = "编辑区域宽度", example = "200")
    private Integer width;

    @Min(value = 64, message = "编辑区域高度不能小于64")
    @Max(value = 2048, message = "编辑区域高度不能超过2048")
    @Schema(description = "编辑区域高度", example = "200")
    private Integer height;

    @Min(value = 1, message = "生成步数不能小于1")
    @Max(value = 100, message = "生成步数不能超过100")
    @Schema(description = "生成步数", example = "20")
    private Integer steps = 20;

    @DecimalMin(value = "0.1", message = "CFG值不能小于0.1")
    @DecimalMax(value = "30.0", message = "CFG值不能超过30.0")
    @Schema(description = "CFG值", example = "7.5")
    private Double cfgScale = 7.5;

    @Schema(description = "编辑模式：LOCAL(本地模型)/CLOUD(云服务)", example = "LOCAL")
    private String editMode = "LOCAL";

    @Schema(description = "模型名称（本地模式时使用）", example = "stable-diffusion-inpainting")
    private String modelName;

    @Schema(description = "扩展参数")
    private Map<String, Object> extendParams;
}
