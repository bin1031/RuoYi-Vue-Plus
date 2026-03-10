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

    /**
     * 从 MyBatis-Plus Page 构建分页 VO
     */
    public static H5ComponentCategoryPageVO from(Page<H5ComponentCategoryTreeVO> page) {
        H5ComponentCategoryPageVO vo = new H5ComponentCategoryPageVO();
        vo.setList(page.getRecords());
        vo.setTotal(page.getTotal());
        vo.setPageNum((int) page.getCurrent());
        vo.setPageSize((int) page.getSize());
        vo.setPages((int) ((page.getTotal() + page.getSize() - 1) / page.getSize()));
        return vo;
    }
}
