package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.H5ComponentCategoryDao;
import com.luban.api.dto.H5ComponentCategoryQueryDTO;
import com.luban.api.entity.H5ComponentCategory;
import com.luban.api.service.H5ComponentCategoryService;
import com.luban.api.vo.H5ComponentCategoryPageVO;
import com.luban.api.vo.H5ComponentCategoryTreeVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    public List<H5ComponentCategoryTreeVO> getCategoryTree() {
        // 一次性查询所有分类（排除已删除的）
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(H5ComponentCategory::getParentId, H5ComponentCategory::getSort);

        List<H5ComponentCategory> allCategories = baseMapper.selectList(wrapper);

        // 转换为 VO
        List<H5ComponentCategoryTreeVO> allVOs = allCategories.stream()
                .map(this::convertToTreeVO)
                .toList();

        // 构建树形结构
        return buildTree(allVOs);
    }

    /**
     * 构建树形结构
     *
     * @param allNodes 所有节点
     * @return 树形结构（只包含一级分类）
     */
    private List<H5ComponentCategoryTreeVO> buildTree(List<H5ComponentCategoryTreeVO> allNodes) {
        List<H5ComponentCategoryTreeVO> tree = new ArrayList<>();

        // 使用 Map 提高查找效率
        Map<Long, H5ComponentCategoryTreeVO> nodeMap = allNodes.stream()
                .collect(Collectors.toMap(
                        H5ComponentCategoryTreeVO::getId,
                        vo -> vo
                ));

        // 遍历所有节点，构建父子关系
        for (H5ComponentCategoryTreeVO node : allNodes) {
            if (node.getParentId() == null || node.getParentId() == 0) {
                // 一级分类直接添加到树中
                tree.add(node);
            } else {
                // 子分类添加到父分类的 children 中
                H5ComponentCategoryTreeVO parent = nodeMap.get(node.getParentId());
                if (parent != null) {
                    parent.getChildren().add(node);
                }
            }
        }

        return tree;
    }

    /**
     * 转换为树形 VO
     */
    private H5ComponentCategoryTreeVO convertToTreeVO(H5ComponentCategory entity) {
        H5ComponentCategoryTreeVO vo = new H5ComponentCategoryTreeVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    @Override
    public H5ComponentCategoryPageVO pageCategories(H5ComponentCategoryQueryDTO queryDTO) {
        // 构建查询条件
        LambdaQueryWrapper<H5ComponentCategory> wrapper = new LambdaQueryWrapper<>();

        // 如果 parentId 为 null，默认查询一级分类（parentId = 0）
        if (queryDTO.getParentId() == null) {
            wrapper.eq(H5ComponentCategory::getParentId, 0L);
        } else {
            // 否则查询指定 parentId 的子分类
            wrapper.eq(H5ComponentCategory::getParentId, queryDTO.getParentId());
        }

        // 类型过滤
        wrapper.eq(queryDTO.getType() != null && !queryDTO.getType().isBlank(),H5ComponentCategory::getType, queryDTO.getType())
        .like(queryDTO.getName() != null && !queryDTO.getName().isBlank(),H5ComponentCategory::getName, queryDTO.getName());


        // 排序
        wrapper.orderByAsc(H5ComponentCategory::getSort);

        // 分页参数
        int pageNum = queryDTO.getPage() != null ? queryDTO.getPage() : 1;
        int pageSize = queryDTO.getSize() != null ? queryDTO.getSize() : 10;

        // 执行分页查询
        Page<H5ComponentCategory> page = new Page<>(pageNum, pageSize);
        Page<H5ComponentCategory> resultPage = baseMapper.selectPage(page, wrapper);

        // 构建返回结果
        H5ComponentCategoryPageVO pageVO = new H5ComponentCategoryPageVO();
        pageVO.setList(resultPage.getRecords());
        pageVO.setTotal(resultPage.getTotal());
        pageVO.setPageNum((int) resultPage.getCurrent());
        pageVO.setPageSize((int) resultPage.getSize());
        pageVO.setHasPrevious(resultPage.getCurrent() > 1);
        pageVO.setHasNext(resultPage.getCurrent() < resultPage.getPages());

        return pageVO;
    }
}
