
package org.dromara.md.h5.api.dto;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

/**
 * H5 组件创建/更新 DTO
 *
 * @author system
 * @since 2026-03-12
 */
@Data
@Validated
public class H5ComponentDTO {

    /**
     * 组件 ID（更新时使用）
     */
    @Parameter(description = "组件 ID（更新时使用）")
    private Long id;

    /**
     * 组件名称
     */
    @Parameter(description = "组件名称", required = true)
    @NotBlank(message = "组件名称不能为空")
    private String name;

    /**
     * 组件类型 (text/image/form/map/background/music)
     */
    @Parameter(description = "组件类型 (text/image/form/map/background/music)", required = true)
    @NotBlank(message = "组件类型不能为空")
    private String type;

    /**
     * 缩略图 URL
     */
    @Parameter(description = "缩略图 URL")
    private String thumbnailUrl;

    /**
     * 预览图 URL
     */
    @Parameter(description = "预览图 URL")
    private String previewUrl;

    /**
     * 组件完整配置数据 (Map 格式)
     */
    @Parameter(description = "组件完整配置数据 (Map 格式)")
    private Map<String, Object> content;

    /**
     * 使用次数统计
     */
    @Parameter(description = "使用次数统计")
    private Long usageCount;

    /**
     * 点赞数量
     */
    @Parameter(description = "点赞数量")
    private Long likeCount;

    /**
     * 是否付费组件 (1:是 0:否)
     */
    @Parameter(description = "是否付费组件 (1:是 0:否)")
    private Integer isPremium;

    /**
     * 是否系统预设 (1:是 0:否)
     */
    @Parameter(description = "是否系统预设 (1:是 0:否)")
    private Integer isSystem;

    /**
     * 状态 (1:启用 0:禁用)
     */
    @Parameter(description = "状态 (1:启用 0:禁用)")
    private Integer status;

    /**
     * 备注说明
     */
    @Parameter(description = "备注说明")
    private String remark;

    /**
     * 分类 ID 列表
     */
    @Parameter(description = "分类 ID 列表")
    private List<Long> categoryIds;

    /**
     * 标签 ID 列表
     */
    @Parameter(description = "标签 ID 列表")
    private List<Long> tagIds;
}
