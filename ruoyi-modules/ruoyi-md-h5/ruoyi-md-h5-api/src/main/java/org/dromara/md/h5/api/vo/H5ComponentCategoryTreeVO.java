package org.dromara.md.h5.api.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * H5 组件分类树形结构 VO
 *
 * @author system
 * @since 2026-03-06
 */
@Data
public class H5ComponentCategoryTreeVO {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 父分类 ID(0 为一级分类)
     */
    private Long parentId;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 分类类型 (text/image/extension/background/music)
     */
    private String type;

    /**
     * 排序值
     */
    private Integer sort;

    /**
     * 分类图标 URL
     */
    private String icon;

    /**
     * 分类描述
     */
    private String description;

    /**
     * 是否系统预设 (1:是 0:否)
     */
    private Integer isSystem;

    /**
     * 创建时间 (Unix 时间戳秒级)
     */
    private Long createTime;

    /**
     * 子分类列表
     */
    private List<H5ComponentCategoryTreeVO> children = new ArrayList<>();
}
