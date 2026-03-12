package com.luban.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.luban.api.dto.H5ComponentDTO;
import com.luban.api.entity.H5Component;
import com.luban.api.vo.H5ComponentVO;

import java.util.List;
import java.util.Map;

/**
 * H5 组件服务接口
 *
 * @author system
 * @since 2026-03-06
 */
public interface H5ComponentService {

    /**
     * 根据 ID 查询组件
     *
     * @param id 组件 ID
     * @return 组件信息
     */
    H5ComponentVO getById(Long id);

    /**
     * 分页查询组件列表
     *
     * @param page 页码
     * @param pageSize 每页大小
     * @param type 组件类型 (可选)
     * @param keyword 搜索关键词 (可选)
     * @param categoryId 分类 ID(可选)
     * @param tagId 标签 ID(可选)
     * @return 分页数据
     */
    Page<H5ComponentVO> getPage(Integer page, Integer pageSize, String type, String keyword, Long categoryId, Long tagId);

    /**
     * 创建组件
     *
     * @param dto 组件信息 DTO
     * @return 组件 ID
     */
    Long create(H5ComponentDTO dto);

    /**
     * 更新组件
     *
     * @param dto 组件信息 DTO
     */
    void update(H5ComponentDTO dto);

    /**
     * 删除组件
     *
     * @param id 组件 ID
     */
    void deleteById(Long id);

    /**
     * 批量删除组件
     *
     * @param ids 组件 ID 列表
     */
    void deleteBatch(List<Long> ids);

    /**
     * 增加使用次数
     *
     * @param id 组件 ID
     */
    void incrementUsageCount(Long id);

    /**
     * 增加点赞数
     *
     * @param id 组件 ID
     */
    void incrementLikeCount(Long id);

    /**
     * 获取热门组件
     *
     * @param type 组件类型 (可选)
     * @param limit 数量限制
     * @return 组件列表
     */
    List<H5ComponentVO> getHotComponents(String type, Integer limit);

    /**
     * 查询指定分类下排行前 6 的组件
     *
     * @param pageSize 每页大小
     * @param categoryIds 分类 IDS
     * @return Map<分类 ID, 组件列表>
     */
    Map<Long, List<H5ComponentVO>> getPageByTopComponents(Integer pageSize, List<Long> categoryIds);
}
