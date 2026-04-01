package org.dromara.md.h5.api.dto;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 查询分类下热门组件请求 DTO
 *
 * @author system
 * @since 2026-03-12
 */
@Data
public class H5ComponentTopQueryDTO {

    @NotNull(message = "每页大小不能为空")
    @Parameter(description = "每页大小", required = true)
    private Integer pageSize;

    @NotNull(message = "分类 IDS 不能为空")
    @Parameter(description = "分类 IDS", required = true)
    private List<Long> categoryIds;
}
