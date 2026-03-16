package org.dromara.ai.api.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * AI图片生成结果VO
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@Schema(description = "AI图片生成结果")
public class AiImageVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "图片ID")
    private Long id;

    @Schema(description = "图片URL")
    private String imageUrl;

    @Schema(description = "缩略图URL")
    private String thumbnailUrl;

    @Schema(description = "原图URL（编辑时）")
    private String originalImageUrl;

    @Schema(description = "生成描述")
    private String prompt;

    @Schema(description = "负面描述")
    private String negativePrompt;

    @Schema(description = "图片宽度")
    private Integer width;

    @Schema(description = "图片高度")
    private Integer height;

    @Schema(description = "文件大小（字节）")
    private Long fileSize;

    @Schema(description = "文件格式")
    private String fileFormat;

    @Schema(description = "生成模式：LOCAL/CLOUD")
    private String generateMode;

    @Schema(description = "使用的模型名称")
    private String modelName;

    @Schema(description = "生成耗时（毫秒）")
    private Long generateTime;

    @Schema(description = "生成状态：SUCCESS/FAIL/PENDING")
    private String status;

    @Schema(description = "错误信息")
    private String errorMessage;

    @Schema(description = "生成参数")
    private String generateParams;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    private String createBy;
}
