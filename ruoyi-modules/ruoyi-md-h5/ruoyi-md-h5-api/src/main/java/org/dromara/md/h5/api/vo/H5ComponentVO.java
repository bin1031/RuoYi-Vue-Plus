package org.dromara.md.h5.api.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * H5 组件 VO
 *
 * @author system
 * @since 2026-03-06
 */
@Data
@Schema(description = "H5 组件信息")
public class H5ComponentVO {

    @Schema(description = "组件 ID")
    private Long id;

    @Schema(description = "组件名称")
    private String name;

    @Schema(description = "组件类型 (text/image/form/map/background/music)")
    private String type;

    @Schema(description = "缩略图 URL")
    private String thumbnailUrl;

    @Schema(description = "预览图 URL")
    private String previewUrl;

    @Schema(description = "组件完整配置数据 (JSON 格式)")
    private String content;

    @Schema(description = "使用次数统计")
    private Long usageCount;

    @Schema(description = "点赞数量")
    private Long likeCount;

    @Schema(description = "是否付费组件 (1:是 0:否)")
    private Integer isPremium;

    @Schema(description = "状态 (1:启用 0:禁用)")
    private Integer status;

    @Schema(description = "备注说明")
    private String remark;

    @Schema(description = "创建时间 (Unix 时间戳秒级)")
    private Long createTime;

    @Schema(description = "更新时间 (Unix 时间戳秒级)")
    private Long updateTime;

    @Schema(description = "关联的分类 ID 列表")
    private List<Long> categoryIds;

    @Schema(description = "关联的标签 ID 列表")
    private List<Long> tagIds;
}
