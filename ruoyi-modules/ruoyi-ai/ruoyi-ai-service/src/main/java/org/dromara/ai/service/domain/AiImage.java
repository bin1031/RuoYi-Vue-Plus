package org.dromara.ai.service.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * AI图片生成记录实体
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ai_image")
public class AiImage extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 图片URL */
    private String imageUrl;

    /** 缩略图URL */
    private String thumbnailUrl;

    /** 原图片URL（编辑时） */
    private String originalImageUrl;

    /** 生成描述 */
    private String prompt;

    /** 负面描述 */
    private String negativePrompt;

    /** 图片宽度 */
    private Integer width;

    /** 图片高度 */
    private Integer height;

    /** 文件大小（字节） */
    private Long fileSize;

    /** 文件格式 */
    private String fileFormat;

    /** 生成模式：LOCAL/CLOUD */
    private String generateMode;

    /** 使用的模型名称 */
    private String modelName;

    /** 生成耗时（毫秒） */
    private Long generateTime;

    /** 生成状态：PENDING/PROCESSING/SUCCESS/FAIL/TIMEOUT */
    private String status;

    /** 错误信息 */
    private String errorMessage;

    /** 生成参数（JSON） */
    private String generateParams;

    /** 删除标志 */
    @TableLogic
    private String delFlag;
}
