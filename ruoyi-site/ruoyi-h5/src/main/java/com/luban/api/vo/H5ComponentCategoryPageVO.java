package com.luban.api.vo;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

/**
 * H5 组件分类分页查询结果 VO
 *
 * @author system
 * @since 2026-03-06
 */
@Data
public class H5ComponentCategoryPageVO {

    /**
     * 分类列表
     */
    private List<H5ComponentCategoryTreeVO> list;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码
     */
    private Integer pageNum;

    /**
     * 每页大小
     */
    private Integer pageSize;

    /**
     * 总页数
     */
    private Integer pages;

}
