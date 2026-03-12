package com.luban.api.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.H5ComponentCategoryRelDao;
import com.luban.api.dao.H5ComponentDao;
import com.luban.api.dao.H5ComponentTagRelDao;
import com.luban.api.dto.H5ComponentDTO;
import com.luban.api.entity.H5Component;
import com.luban.api.entity.H5ComponentCategory;
import com.luban.api.entity.H5ComponentCategoryRel;
import com.luban.api.entity.H5ComponentTagRel;
import com.luban.api.service.H5ComponentService;
import com.luban.api.convert.H5ComponentConvert;
import com.luban.api.vo.H5ComponentVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

/**
 * H5 组件服务实现类
 *
 * @author system
 * @since 2026-03-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class H5ComponentServiceImpl extends ServiceImpl<H5ComponentDao, H5Component> implements H5ComponentService {

    private final H5ComponentDao h5ComponentDao;
    private final H5ComponentCategoryRelDao h5ComponentCategoryRelDao;
    private final H5ComponentTagRelDao h5ComponentTagRelDao;

    @Override
    public H5ComponentVO getById(Long id) {
        H5Component component = baseMapper.selectById(id);
        return H5ComponentConvert.INSTANCE.toVO(component);
    }

    @Override
    public Page<H5ComponentVO> getPage(Integer page, Integer pageSize, String type, String keyword, Long categoryId, Long tagId) {
        Page<H5Component> mpPage = new Page<>(page, pageSize);

        LambdaQueryWrapper<H5Component> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5Component::getStatus, 1); // 只查询启用的组件

        wrapper.eq(StrUtil.isNotBlank(type), H5Component::getType, type);

        if (StrUtil.isNotBlank(keyword)) {
            wrapper.and(w -> w.like(H5Component::getName, keyword)
                    .or().like(H5Component::getRemark, keyword));
        }

        // 按分类筛选
        if (categoryId != null) {
            List<Long> componentIds = getComponentIdsByCategory(categoryId);
            if (componentIds.isEmpty()) {
                return new Page<H5ComponentVO>(page, pageSize).setRecords(List.of());
            }
            wrapper.in(H5Component::getId, componentIds);
        }

        // 按标签筛选
        if (tagId != null) {
            List<Long> componentIds = getComponentIdsByTag(tagId);
            if (componentIds.isEmpty()) {
                return new Page<H5ComponentVO>(page, pageSize).setRecords(List.of());
            }
            wrapper.in(H5Component::getId, componentIds);
        }

        wrapper.orderByDesc(H5Component::getUsageCount)
                .orderByDesc(H5Component::getCreateTime);

        Page<H5Component> resultPage = baseMapper.selectPage(mpPage, wrapper);

        Page<H5ComponentVO> voPage = new Page<>(resultPage.getCurrent(), resultPage.getSize(), resultPage.getTotal());
        List<H5ComponentVO> voList = resultPage.getRecords().stream()
                .map(H5ComponentConvert.INSTANCE::toVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);

        return voPage;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(H5ComponentDTO dto) {
        long now = Instant.now().getEpochSecond();

        // 转换为实体对象
        H5Component component = H5ComponentConvert.INSTANCE.toEntity(dto);

        // 初始化数据
        component.setCreateTime(now);
        component.setUpdateTime(now);
        component.setUsageCount(0L);
        component.setLikeCount(0L);
        component.setStatus(1);

        baseMapper.insert(component);

        // 保存分类关联
        List<Long> categoryIds = dto.getCategoryIds();
        if (categoryIds != null && !categoryIds.isEmpty()) {
            saveCategoryRels(component.getId(), categoryIds, now);
        }

        // 保存标签关联
        List<Long> tagIds = dto.getTagIds();
        if (tagIds != null && !tagIds.isEmpty()) {
            saveTagRels(component.getId(), tagIds, now);
        }

        return component.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(H5ComponentDTO dto) {
        long now = Instant.now().getEpochSecond();

        // 转换为实体对象
        H5Component component = H5ComponentConvert.INSTANCE.toEntity(dto);
        component.setUpdateTime(now);
        
        baseMapper.updateById(component);

        // 更新分类关联
        List<Long> categoryIds = dto.getCategoryIds();
        if (categoryIds != null) {
            deleteCategoryRels(component.getId());
            if (!categoryIds.isEmpty()) {
                saveCategoryRels(component.getId(), categoryIds, now);
            }
        }

        // 更新标签关联
        List<Long> tagIds = dto.getTagIds();
        if (tagIds != null) {
            deleteTagRels(component.getId());
            if (!tagIds.isEmpty()) {
                saveTagRels(component.getId(), tagIds, now);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        // 删除组件
        baseMapper.deleteById(id);

        // 删除分类关联
        deleteCategoryRels(id);

        // 删除标签关联
        deleteTagRels(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        ids.forEach(this::deleteById);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void incrementUsageCount(Long id) {
        H5Component component = baseMapper.selectById(id);
        if (component != null) {
            component.setUsageCount(component.getUsageCount() + 1);
            component.setUpdateTime(Instant.now().getEpochSecond());
            baseMapper.updateById(component);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void incrementLikeCount(Long id) {
        H5Component component = baseMapper.selectById(id);
        if (component != null) {
            component.setLikeCount(component.getLikeCount() + 1);
            component.setUpdateTime(Instant.now().getEpochSecond());
            baseMapper.updateById(component);
        }
    }

    @Override
    public List<H5ComponentVO> getHotComponents(String type, Integer limit) {
        LambdaQueryWrapper<H5Component> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5Component::getStatus, 1);

        if (StrUtil.isNotBlank(type)) {
            wrapper.eq(H5Component::getType, type);
        }

        wrapper.orderByDesc(H5Component::getUsageCount)
                .last("LIMIT " + limit);

        List<H5Component> components = baseMapper.selectList(wrapper);
        return components.stream()
                .map(H5ComponentConvert.INSTANCE::toVO)
                .collect(Collectors.toList());
    }

    @Override
    public Map<Long, List<H5ComponentVO>> getPageByTopComponents(Integer pageSize, List<Long> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return new HashMap<>();
        }
            
        Map<Long, List<H5ComponentVO>> resultMap = new HashMap<>();
        for (Long categoryId : categoryIds) {
            List<H5Component> components = h5ComponentDao.selectTopComponentsByCategory(categoryId, pageSize);
            List<H5ComponentVO> vos = components.stream()
                    .map(H5ComponentConvert.INSTANCE::toVO)
                    .toList();
            resultMap.put(categoryId, vos);
        }
            
        return resultMap;
    }

    private List<Long> getComponentIdsByCategory(Long categoryId) {
        LambdaQueryWrapper<H5ComponentCategoryRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategoryRel::getCategoryId, categoryId);
        wrapper.select(H5ComponentCategoryRel::getComponentId);

        return h5ComponentCategoryRelDao.selectList(wrapper).stream()
                .map(H5ComponentCategoryRel::getComponentId)
                .collect(Collectors.toList());
    }

    private List<Long> getComponentIdsByTag(Long tagId) {
        LambdaQueryWrapper<H5ComponentTagRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentTagRel::getTagId, tagId);
        wrapper.select(H5ComponentTagRel::getComponentId);

        return h5ComponentTagRelDao.selectList(wrapper).stream()
                .map(H5ComponentTagRel::getComponentId)
                .collect(Collectors.toList());
    }

    private void saveCategoryRels(Long componentId, List<Long> categoryIds, long createTime) {
        List<H5ComponentCategoryRel> rels = categoryIds.stream()
                .map(categoryId -> new H5ComponentCategoryRel(null, componentId, categoryId, createTime))
                .collect(Collectors.toList());

        rels.forEach(h5ComponentCategoryRelDao::insert);
    }

    private void saveTagRels(Long componentId, List<Long> tagIds, long createTime) {
        List<H5ComponentTagRel> rels = tagIds.stream()
                .map(tagId -> new H5ComponentTagRel(null, componentId, tagId, createTime))
                .collect(Collectors.toList());

        rels.forEach(h5ComponentTagRelDao::insert);
    }

    private void deleteCategoryRels(Long componentId) {
        LambdaQueryWrapper<H5ComponentCategoryRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentCategoryRel::getComponentId, componentId);
        h5ComponentCategoryRelDao.delete(wrapper);
    }

    private void deleteTagRels(Long componentId) {
        LambdaQueryWrapper<H5ComponentTagRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5ComponentTagRel::getComponentId, componentId);
        h5ComponentTagRelDao.delete(wrapper);
    }
}
