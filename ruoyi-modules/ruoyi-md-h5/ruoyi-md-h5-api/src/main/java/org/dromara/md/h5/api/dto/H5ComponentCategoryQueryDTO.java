package org.dromara.md.h5.api.dto;

import lombok.Data;

/**
 * H5 组件分类查询 DTO
 *
 * @author system
 * @since 2026-03-06
 */
@Data
public class H5ComponentCategoryQueryDTO {

    /**
     * 页码
     */
    private Integer pageNum = 1;

    /**
     * 每页大小
     */
    private Integer pageSize = 10;

    /**
     * 父分类 ID（不传或为 0 时查询一级分类）
     */
    private Long parentId;

    /**
     * 分类类型
     */
    private String type;

    /**
     * 搜索关键词
     */
    private String keyword;
}
