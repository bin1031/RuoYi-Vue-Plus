package org.dromara.ai.api.domain.dto.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.PageQuery;

import java.time.LocalDateTime;

/**
 * AI图片分页查询DTO
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "AI图片分页查询")
public class AiImagePageQueryDTO extends PageQuery {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生成描述关键词")
    private String promptKeyword;

    @Schema(description = "生成模式：LOCAL/CLOUD")
    private String generateMode;

    @Schema(description = "模型名称")
    private String modelName;

    @Schema(description = "生成状态：PENDING/PROCESSING/SUCCESS/FAIL/TIMEOUT")
    private String status;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "开始时间")
    private LocalDateTime beginTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
