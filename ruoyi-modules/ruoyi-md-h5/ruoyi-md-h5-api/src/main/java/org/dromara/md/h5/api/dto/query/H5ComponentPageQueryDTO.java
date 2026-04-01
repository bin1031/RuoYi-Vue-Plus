package org.dromara.md.h5.api.dto.query;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * H5 组件分页查询 DTO
 *
 * @author system
 * @since 2026-03-15
 */
@Data
public class H5ComponentPageQueryDTO {

    /**
     * 页码
     */
    @Parameter(description = "页码", required = true)
    @NotNull(message = "页码不能为空")
    private Integer page;

    /**
     * 每页大小
     */
    @Parameter(description = "每页大小", required = true)
    @NotNull(message = "每页大小不能为空")
    private Integer pageSize;

    /**
     * 组件类型 (text/image/form/map/background/music)
     */
    @Parameter(description = "组件类型 (text/image/form/map/background/music)")
    private String type;

    /**
     * 搜索关键词（支持名称和描述模糊搜索）
     */
    @Parameter(description = "搜索关键词")
    private String keyword;

    /**
     * 分类 ID（包含所有子分类）
     */
    @Parameter(description = "分类 ID（包含所有子分类）")
    private Long categoryId;

    /**
     * 标签 ID
     */
    @Parameter(description = "标签 ID")
    private Long tagId;
}
