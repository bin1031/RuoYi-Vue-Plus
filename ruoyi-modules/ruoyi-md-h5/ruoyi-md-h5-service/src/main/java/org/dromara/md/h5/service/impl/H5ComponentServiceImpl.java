package org.dromara.md.h5.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.md.h5.convert.H5ComponentConvert;
import org.dromara.md.h5.mapper.mapper.H5ComponentCategoryDao;
import org.dromara.md.h5.mapper.mapper.H5ComponentCategoryRelDao;
import org.dromara.md.h5.mapper.mapper.H5ComponentDao;
import org.dromara.md.h5.mapper.mapper.H5ComponentTagRelDao;
import org.dromara.md.h5.api.dto.H5ComponentDTO;
import org.dromara.md.h5.api.dto.query.H5ComponentPageQueryDTO;
import org.dromara.md.h5.mapper.entity.H5Component;
import org.dromara.md.h5.mapper.entity.H5ComponentCategory;
import org.dromara.md.h5.mapper.entity.H5ComponentCategoryRel;
import org.dromara.md.h5.mapper.entity.H5ComponentTagRel;
import org.dromara.md.h5.service.H5ComponentService;
import org.dromara.md.h5.api.vo.H5ComponentVO;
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
    private final H5ComponentCategoryDao h5ComponentCategoryDao;
    private final H5ComponentCategoryRelDao h5ComponentCategoryRelDao;
    private final H5ComponentTagRelDao h5ComponentTagRelDao;

    @Override
    public H5ComponentVO getById(Long id) {
        H5Component component = baseMapper.selectById(id);
        return H5ComponentConvert.INSTANCE.toVO(component);
    }

    @Override
    public Page<H5ComponentVO> getPage(H5ComponentPageQueryDTO queryDTO) {
        //将参数封装成对象，方便后续加参数
        Map<String, Object> params = new HashMap<>();
        params.put("type", queryDTO.getType());
        params.put("keyword", queryDTO.getKeyword());
        params.put("tagId", queryDTO.getTagId());

        //categoryId 查询出所有子集一起查询
        List<Long> categoryIds = new ArrayList<>();
        if (queryDTO.getCategoryId() != null) {
            categoryIds.add(queryDTO.getCategoryId());
            // 查询所有子分类ID
            List<Long> childCategoryIds = getChildCategoryIds(queryDTO.getCategoryId());
            categoryIds.addAll(childCategoryIds);
        }
        params.put("categoryIds", categoryIds);

        //使用xml sql 分页查询
        Page<H5Component> resultPage = new Page<>(queryDTO.getPage(), queryDTO.getPageSize());
        List<H5Component> componentList = h5ComponentDao.selectPageList(resultPage, params);
        resultPage.setRecords(componentList);

        Page<H5ComponentVO> voPage = new Page<>(resultPage.getCurrent(), resultPage.getSize(), resultPage.getTotal());
        List<H5ComponentVO> voList = resultPage.getRecords().stream()
                .map(H5ComponentConvert.INSTANCE::toVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);

        return voPage;
    }

    /**
     * 获取指定分类的所有子分类ID（优化版本-无缓存）
     * @param parentId 父分类ID
     * @return 子分类ID列表
     */
    private List<Long> getChildCategoryIds(Long parentId) {
        //TODO 还有优化的空间
        // 一次性查询所有分类，只获取需要的字段（id和parentId）
        List<H5ComponentCategory> allCategories = h5ComponentCategoryDao.selectList(
            new LambdaQueryWrapper<H5ComponentCategory>()
                .select(H5ComponentCategory::getId, H5ComponentCategory::getParentId)
        );

        // 构建父分类到子分类的映射
        Map<Long, List<Long>> parentChildMap = allCategories.stream()
            .collect(Collectors.groupingBy(
                H5ComponentCategory::getParentId,
                Collectors.mapping(H5ComponentCategory::getId, Collectors.toList())
            ));

        // 收集所有子分类ID
        Set<Long> allChildIds = new HashSet<>();
        collectChildIds(parentId, parentChildMap, allChildIds);

        return new ArrayList<>(allChildIds);
    }

    /**
     * 递归收集子分类ID
     * @param parentId 父分类ID
     * @param parentChildMap 父子关系映射
     * @param result 结果集合
     */
    private void collectChildIds(Long parentId, Map<Long, List<Long>> parentChildMap, Set<Long> result) {
        List<Long> childIds = parentChildMap.getOrDefault(parentId, Collections.emptyList());
        for (Long childId : childIds) {
            result.add(childId);
            // 递归收集子分类的子分类
            collectChildIds(childId, parentChildMap, result);
        }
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
