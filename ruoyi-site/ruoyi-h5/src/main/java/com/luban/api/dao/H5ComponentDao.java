package com.luban.api.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.luban.api.entity.H5Component;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * H5 组件 Mapper 接口
 *
 * @author system
 * @since 2026-03-06
 */
@Mapper
public interface H5ComponentDao extends BaseMapper<H5Component> {

    /**
     * 查询指定分类下的热门组件
     * @param categoryId 分类 ID
     * @param pageSize 每页大小
     * @return 组件列表
     */
    List<H5Component> selectTopComponentsByCategory(@Param("categoryId") Long categoryId, @Param("pageSize") Integer pageSize);
}
