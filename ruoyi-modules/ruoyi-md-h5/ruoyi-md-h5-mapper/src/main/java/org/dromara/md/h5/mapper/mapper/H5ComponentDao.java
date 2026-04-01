package org.dromara.md.h5.mapper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.dromara.md.h5.mapper.entity.H5Component;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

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

    /**
     * 分页查询组件列表
     * @param page 分页对象
     * @param params 查询参数
     * @return 组件列表
     */
    List<H5Component> selectPageList(@Param("page") com.baomidou.mybatisplus.extension.plugins.pagination.Page<H5Component> page,
                                    @Param("params") Map<String, Object> params);
}
