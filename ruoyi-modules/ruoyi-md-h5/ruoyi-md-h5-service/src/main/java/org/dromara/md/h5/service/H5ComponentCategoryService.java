package org.dromara.md.h5.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.md.h5.api.dto.H5ComponentCategoryQueryDTO;
import org.dromara.md.h5.mapper.entity.H5ComponentCategory;
import org.dromara.md.h5.api.vo.H5ComponentCategoryTreeVO;

import java.util.List;

/**
 * H5 组件分类服务接口
 *
 * @author system
 * @since 2026-03-06
 */
public interface H5ComponentCategoryService {

//    /**
//     * 查询所有一级分类
//     *
//     * @return 一级分类列表
//     */
//    List<H5ComponentCategory> getTopLevelCategories();
//
//    /**
//     * 根据父分类 ID 查询子分类
//     *
//     * @param parentId 父分类 ID
//     * @return 子分类列表
//     */
//    List<H5ComponentCategory> getChildCategories(Long parentId);

    /**
     * 根据类型查询分类
     *
     * @param type 组件类型
     * @return 分类列表
     */
    List<H5ComponentCategory> getCategoriesByType(String type);

    /**
     * 创建分类
     *
     * @param category 分类信息
     * @return 分类 ID
     */
    Long create(H5ComponentCategory category);

    /**
     * 更新分类
     *
     * @param category 分类信息
     */
    void update(H5ComponentCategory category);

    /**
     * 删除分类
     *
     * @param id 分类 ID
     */
    void deleteById(Long id);

    /**
     * 获取分类树形结构
     *
     * @return 树形分类列表
     */
    List<H5ComponentCategoryTreeVO> getCategoryTree();

    /**
     * 分页查询分类（支持一级分类和子分类）
     *
     * @param queryDTO 查询参数
     * @return 分页查询结果
     */
    Page<H5ComponentCategory> pageCategories(H5ComponentCategoryQueryDTO queryDTO);
}
