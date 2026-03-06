package com.luban.api.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.H5ComponentCategoryDao;
import com.luban.api.entity.H5ComponentCategory;
import com.luban.api.service.H5ComponentCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

/**
 * H5 组件分类服务实现类
 *
 * @author system
 * @since 2026-03-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class H5ComponentCategoryServiceImpl extends ServiceImpl<H5ComponentCategoryDao, H5ComponentCategory> implements H5ComponentCategoryService {

    private final H5ComponentCategoryDao h5ComponentCategoryDao;

    @Override
    public List<H5ComponentCategory> getTopLevelCategories() {
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategory::getParentId, 0L)
                .orderByAsc(H5ComponentCategory::getSort);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<H5ComponentCategory> getChildCategories(Long parentId) {
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategory::getParentId, parentId)
                .orderByAsc(H5ComponentCategory::getSort);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<H5ComponentCategory> getCategoriesByType(String type) {
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategory::getType, type)
                .orderByAsc(H5ComponentCategory::getParentId)
                .orderByAsc(H5ComponentCategory::getSort);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public Long create(H5ComponentCategory category) {
        long now = Instant.now().getEpochSecond();
        
        if (category.getParentId() == null) {
            category.setParentId(0L);
        }
        
        category.setCreateTime(now);
        category.setUpdateTime(now);
        
        baseMapper.insert(category);
        
        return category.getId();
    }

    @Override
    public void update(H5ComponentCategory category) {
        category.setUpdateTime(Instant.now().getEpochSecond());
        baseMapper.updateById(category);
    }

    @Override
    public void deleteById(Long id) {
        // 检查是否有子分类
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategory::getParentId, id);
        Long count = baseMapper.selectCount(wrapper);
        
        if (count > 0) {
            throw new RuntimeException("该分类下存在子分类，无法删除");
        }
        
        baseMapper.deleteById(id);
    }

    @Override
    public List<H5ComponentCategory> getCategoryTree() {
        // 查询所有一级分类
        List<H5ComponentCategory> topLevelCategories = getTopLevelCategories();
        
        // 为每个一级分类查询子分类
        for (H5ComponentCategory topLevel : topLevelCategories) {
            List<H5ComponentCategory> childCategories = getChildCategories(topLevel.getId());
            // 这里简单处理，实际可以考虑使用专门的树形结构 VO
            if (!childCategories.isEmpty()) {
                // 可以在返回时添加额外信息
                log.debug("分类 {} 有 {} 个子分类", topLevel.getName(), childCategories.size());
            }
        }
        
        return topLevelCategories;
    }
}
