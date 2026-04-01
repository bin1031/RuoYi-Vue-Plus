package org.dromara.md.h5.service;

import org.dromara.md.h5.mapper.entity.H5Tag;

import java.util.List;

/**
 * H5 组件标签服务接口
 *
 * @author system
 * @since 2026-03-06
 */
public interface H5TagService {

    /**
     * 查询所有标签
     *
     * @return 标签列表
     */
    List<H5Tag> getAllTags();

    /**
     * 查询热门标签
     *
     * @param limit 数量限制
     * @return 热门标签列表
     */
    List<H5Tag> getHotTags(Integer limit);

    /**
     * 根据类型查询标签
     *
     * @param type 组件类型
     * @return 标签列表
     */
    List<H5Tag> getTagsByType(String type);

    /**
     * 创建标签
     *
     * @param tag 标签信息
     * @return 标签 ID
     */
    Long create(H5Tag tag);

    /**
     * 更新标签
     *
     * @param tag 标签信息
     */
    void update(H5Tag tag);

    /**
     * 删除标签
     *
     * @param id 标签 ID
     */
    void deleteById(Long id);

    /**
     * 增加标签使用次数
     *
     * @param id 标签 ID
     */
    void incrementUseCount(Long id);
}
