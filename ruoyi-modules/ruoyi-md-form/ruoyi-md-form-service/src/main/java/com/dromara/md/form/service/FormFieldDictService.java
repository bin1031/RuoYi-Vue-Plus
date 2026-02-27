package com.dromara.md.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dromara.md.form.api.constant.FormFieldDictType;
import com.dromara.md.form.api.dto.DictCodesDTO;
import com.dromara.md.form.api.dto.FormFieldDictDTO;
import com.dromara.md.form.api.dto.FormFieldDictImportDTO;
import com.dromara.md.form.api.dto.FormFieldDictQ;
import com.dromara.md.form.api.vo.FormFieldDictDifyVo;
import com.dromara.md.form.api.vo.FormFieldDictVO;
import com.dromara.md.form.mybatis.entity.FormFieldDict;
import com.dromara.md.form.mybatis.mapper.FormFieldDictMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.tenant.helper.LoginHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.*;
import java.util.stream.Collectors;

/**
 * FormFieldDict Service 实现增删改查业务逻辑
 */
@Slf4j
@Service
public class FormFieldDictService extends ServiceImpl<FormFieldDictMapper, FormFieldDict> {

    /**
     * 创建新的表单字段配置
     *
     * @param dto 表单字段配置对象
     * @return 创建后的表单字段配置对象
     */
    public Long createOrUpdate(FormFieldDictDTO dto) {
        if (countByCode(dto.getConfigType(), dto.getCode(), dto.getId()) > 0) {
            throw new ServiceException("已存在相同的编码：" + dto.getCode());
        }
        if (countByName(dto.getConfigType(), dto.getName(), dto.getId()) > 0) {
            throw new ServiceException("已存在相同的名称：" + dto.getName());
        }
        if (dto.getId() != null && dto.getId().equals(dto.getParentId())) {
            throw new ServiceException("不能设置自己为父级");
        }
        if (dto.getParentId() != null) {
            FormFieldDict parentE = baseMapper.selectById(dto.getParentId());
            Assert.notNull(parentE, "无效的 parentId");
            Assert.isTrue(parentE.getConfigType().equals(dto.getConfigType()), "configType 和 parent字典项的 configType不一样");
        }

        if (dto.getId() == null) {
            //新增
            FormFieldDict entity = new FormFieldDict();
            BeanUtil.copyProperties(dto, entity, "otherFields");
            entity.setDeleted(0);
            entity.setCreateTime(new Date());
            entity.setCreatedBy(LoginHelper.getUserId());
            if (dto.getOtherFields() != null) {
                entity.setOtherFields(JsonUtils.toJsonString(dto.getOtherFields()));
            }
            baseMapper.insert(entity);
            return entity.getId();
        } else {
            //更新
            FormFieldDict entity = new FormFieldDict();
            BeanUtil.copyProperties(dto, entity, "otherFields");
            entity.setUpdateTime(new Date());
            entity.setUpdatedBy(LoginHelper.getUserId());
            if (dto.getOtherFields() != null) {
                entity.setOtherFields(JsonUtils.toJsonString(dto.getOtherFields()));
            }
            baseMapper.updateById(entity);
            return entity.getId();
        }
    }

    public Long importCreate(FormFieldDictImportDTO dto, Long parentId) {
        if (countByCode(dto.getConfigType(), dto.getCode(), null) > 0) {
            throw new ServiceException("已存在相同的编码：" + dto.getCode());
        }
        if (countByName(dto.getConfigType(), dto.getName(), null) > 0) {
            throw new ServiceException("已存在相同的名称：" + dto.getName());
        }
        FormFieldDict entity = new FormFieldDict();
        BeanUtil.copyProperties(dto, entity);
        //新增
        entity.setParentId(parentId);
        entity.setDeleted(0);
        entity.setCreateTime(new Date());
        entity.setCreatedBy(LoginHelper.getUserId());
        baseMapper.insert(entity);
        return entity.getId();
    }

    /**
     * 根据configType获取表单字段配置
     *
     * @param configType configType
     * @param status     status
     * @param level
     * @return 表单字段配置对象
     */
    public List<FormFieldDict> getByConfigType(String configType, Long parentId, Integer status, Integer level) {
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getDeleted, 0)
            .eq(parentId != null, FormFieldDict::getParentId, parentId)
            .isNull(parentId == null, FormFieldDict::getParentId)
            .eq(status != null, FormFieldDict::getStatus, status)
            .orderByAsc(FormFieldDict::getSortOrder, FormFieldDict::getName);

        List<FormFieldDict> dicts = baseMapper.selectList(queryWrapper);

        //level参数过滤
        if (level != null) {
            final int _l;
            if (level < 1) {
                _l = 1;
            } else {
                _l = level;
            }
            return dicts.stream()
                    .filter(dict -> calculateLevel(dict, dicts).equals(_l))
                    .collect(Collectors.toList());
        }
        return dicts;
    }

    /**
     * 分页查询
     *
     * @return
     */
    public IPage<FormFieldDictVO> page(String configType, String queryStr, Integer status, Integer currentPage, Integer numPerPage) {
        //使用MyBatis-Plus分页
        Page<FormFieldDict> page = new Page<>(currentPage, numPerPage);
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .isNull(FormFieldDict::getParentId)
            .eq(FormFieldDict::getDeleted, 0)
            .eq(status != null, FormFieldDict::getStatus, status)
            .and(StrUtil.isNotBlank(queryStr), wrapper ->
                wrapper.like(FormFieldDict::getName, queryStr)
                    .or()
                    .like(FormFieldDict::getCode, queryStr)
            )
            .orderByAsc(FormFieldDict::getSortOrder, FormFieldDict::getName);

        IPage<FormFieldDict> result = baseMapper.selectPage(page, queryWrapper);

        if (result.getRecords().isEmpty()) {
            Page<FormFieldDictVO> emptyPage = new Page<>(currentPage, numPerPage, 0);
            emptyPage.setRecords(new ArrayList<>());
            return emptyPage;
        }

        List<FormFieldDict> allRecords = new ArrayList<>(result.getRecords());

        //查询子节点
        List<Long> pIds = result.getRecords().stream()
            .map(FormFieldDict::getId)
            .collect(Collectors.toList());

        if (!CollUtil.isEmpty(pIds)) {
            allRecords.addAll(findAllChildren(configType, pIds, status, 10));
        }

        //转换为VO并构建树形结构
        List<FormFieldDictVO> vos = BeanUtil.copyToList(allRecords, FormFieldDictVO.class);
        List<FormFieldDictVO> treeVos = buildTree(vos);

        //手动构建返回的IPage
        Page<FormFieldDictVO> voPage = new Page<>(currentPage, numPerPage, result.getTotal());
        voPage.setRecords(treeVos);
        return voPage;
    }

    /**
     * 递归查询所有子节点
     */
    private List<FormFieldDict> findAllChildren(String configType, List<Long> parentIds, Integer status, int maxLevel) {
        if (parentIds.isEmpty() || maxLevel <= 0) {
            return new ArrayList<>();
        }
        List<FormFieldDict> allChildren = new ArrayList<>();

        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getDeleted, 0);

        if (status != null) {
            queryWrapper.eq(FormFieldDict::getStatus, status);
        }
        queryWrapper.in(FormFieldDict::getParentId, parentIds)
                   .orderByAsc(FormFieldDict::getSortOrder, FormFieldDict::getName);

        List<FormFieldDict> directChildren = baseMapper.selectList(queryWrapper);

        if (!directChildren.isEmpty()) {
            allChildren.addAll(directChildren);

            // 递归查询下一层子节点
            List<Long> nextLevelParentIds = directChildren.stream()
                    .map(FormFieldDict::getId)
                    .collect(Collectors.toList());

            List<FormFieldDict> nextLevelChildren = findAllChildren(configType, nextLevelParentIds, status, maxLevel - 1);
            allChildren.addAll(nextLevelChildren);
        }

        return allChildren;
    }

    /**
     * 删除表单字段配置
     *
     * @param id 表单字段配置ID
     * @return 删除结果
     */
    public int delete(Long id) {
        checkDependent(id);
        FormFieldDict entity = new FormFieldDict();
        entity.setId(id);
        entity.setDeleted(1);
        entity.setUpdateTime(new Date());
        entity.setUpdatedBy(LoginHelper.getUserId());
        return baseMapper.updateById(entity);
    }

    /**
     * 删除表单字段配置
     *
     * @param configType configType
     * @return 删除结果
     */
    @Transactional
    public int deleteByConfigType(String configType) {
        FormFieldDict entity = new FormFieldDict();
        entity.setDeleted(1);
        entity.setUpdateTime(new Date());
        entity.setUpdatedBy(LoginHelper.getUserId());

        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getDeleted, 0);

        return baseMapper.update(entity, queryWrapper);
    }

    /**
     * 更新表单字段配置排序
     *
     * @param id        表单字段配置ID
     * @param sortOrder 排序值
     * @return 更新结果
     */
    public int updateSortOrder(Long id, Integer sortOrder) {
        FormFieldDict entity = new FormFieldDict();
        entity.setId(id);
        entity.setSortOrder(sortOrder);
        entity.setUpdateTime(new Date());
        entity.setUpdatedBy(LoginHelper.getUserId());
        return baseMapper.updateById(entity);
    }

    @Transactional
    public Integer updateStatus(Long id, Integer status) {
        Long userId = LoginHelper.getUserId();
        FormFieldDict item = baseMapper.selectById(id);
        if (item == null) {
            return 0;
        }
        if (item.getDeleted() == 1) {
            throw new ServiceException("已删除的表单字段配置不能修改状态");
        }
        //如果有子节点，也要全部修改状态
        updateStatusChildren(item.getConfigType(), Collections.singletonList(item.getId()), status, 0, userId);

        FormFieldDict entity = new FormFieldDict();
        entity.setId(id);
        entity.setStatus(status);
        entity.setUpdateTime(new Date());
        entity.setUpdatedBy(userId);
        return baseMapper.updateById(entity);
    }

    private void updateStatusChildren(String configType, List<Long> pids, Integer status, int depth, Long userId) {
        // 限制递归深度，防止死循环
        if (depth >= 10) {
            throw new ServiceException("树形层级过深，超过10层，无法继续更新状态");
        }

        // 查找所有直接子节点
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .in(FormFieldDict::getParentId, pids)
            .eq(FormFieldDict::getStatus, status == 0 ? 1 : 0)
            .eq(FormFieldDict::getDeleted, 0);
        List<FormFieldDict> children = baseMapper.selectList(queryWrapper);
        if (children.isEmpty()) {
            log.debug("没有找到子节点，结束递归");
            return;
        }

        //更新
        List<Long> _ids = children.stream().map(FormFieldDict::getId).collect(Collectors.toList());
        FormFieldDict updateEntity = new FormFieldDict();
        updateEntity.setStatus(status);
        updateEntity.setUpdateTime(new Date());
        updateEntity.setUpdatedBy(userId);

        LambdaQueryWrapper<FormFieldDict> updateWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .in(FormFieldDict::getId, _ids);
        int i = baseMapper.update(updateEntity, updateWrapper);
        log.debug("更新表单字段配置【{}】结果：{}", _ids, i);
        updateStatusChildren(configType, _ids, status, depth + 1, userId);
    }

    /**
     * 检查字段的关联
     *
     * @param id
     */
    private void checkDependent(Long id) {
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getParentId, id)
            .eq(FormFieldDict::getDeleted, 0);
        List<FormFieldDict> dependentDicts = baseMapper.selectList(queryWrapper);
        if (!dependentDicts.isEmpty()) {
            String sss = "";
            for (FormFieldDict item : dependentDicts) {
                FormFieldDictType byName = FormFieldDictType.getByName(item.getConfigType());
                sss += "【configType：" + item.getConfigType() + "；";
                if (byName != null) {
                    sss += "配置类型：" + FormFieldDictType.getByName(item.getConfigType()) + "；";
                }
                sss += "配置名称：" + item.getName() + "；】";
            }
            throw new RuntimeException("请先删除该字段的子字段：" + sss);
        }
    }

    public List<FormFieldDictDifyVo> getByCodesByLevel(Long agentId, String configType, List<Long> parentIds) {
        if (StrUtil.isEmpty(configType)) {
            return new ArrayList<>();
        }

        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getStatus, 1)
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getDeleted, 0);
        if (CollUtil.isNotEmpty(parentIds)) {
            queryWrapper.in(FormFieldDict::getParentId, parentIds);
        } else {
            queryWrapper.isNull(FormFieldDict::getParentId);
        }

        queryWrapper.orderByAsc(FormFieldDict::getSortOrder, FormFieldDict::getName);
        List<FormFieldDict> dicts = baseMapper.selectList(queryWrapper);

        if (dicts == null) {
            return new ArrayList<>();
        }
        List<FormFieldDictDifyVo> vos = dicts.stream().map(o -> {
            FormFieldDictDifyVo formFieldDictDifyVo = new FormFieldDictDifyVo();
            formFieldDictDifyVo.setId(o.getId());
            formFieldDictDifyVo.setName(o.getName());
            return formFieldDictDifyVo;
        }).collect(Collectors.toList());

        return vos;
    }

    public Map<String, List<FormFieldDictVO>> get(Map<String, FormFieldDictQ> qs) {
        if (qs == null || qs.isEmpty()) {
            return Collections.emptyMap();
        }
        Set<String> configTypes = qs.keySet();

        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .in(FormFieldDict::getConfigType, new ArrayList<>(configTypes))
            .eq(FormFieldDict::getDeleted, 0)
            .orderByAsc(FormFieldDict::getSortOrder, FormFieldDict::getName);

        List<FormFieldDict> dicts = baseMapper.selectList(queryWrapper);

        Map<String, List<FormFieldDict>> result = dicts.stream()
                .collect(
                        Collectors.groupingBy(FormFieldDict::getConfigType)
                );

        //内存中参数进行过滤和转换
        Map<String, List<FormFieldDictVO>> data = new HashMap<>();
        for (String configType : configTypes) {
            if (result.containsKey(configType)) {
                List<FormFieldDict> configTypeDicts = result.get(configType);
                FormFieldDictQ query = qs.get(configType);

                if (query != null) {
                    //过滤状态
                    if (query.getAllStatus() == null || !query.getAllStatus()) {
                        configTypeDicts = configTypeDicts.stream()
                                .filter(item -> item.getStatus() == 1)
                                .collect(Collectors.toList());
                    }

                    //parentCode 过滤
                    if (StrUtil.isNotBlank(query.getParentCode())) {
                        if (query.getParentCodes() == null) {
                            Set<String> set = new HashSet<>();
                            set.add(query.getParentCode());
                            query.setParentCodes(set);
                        } else {
                            query.getParentCodes().add(query.getParentCode());
                        }
                    }

                    //parentCodes 过滤 parentCodes 不存在时，返回为空
                    if (CollUtil.isNotEmpty(query.getParentCodes())) {
                        Set<Long> parentIds = new HashSet<>();
                        for (FormFieldDict pDict : configTypeDicts) {
                            if (query.getParentCodes().contains(pDict.getCode())) {
                                parentIds.add(pDict.getId());
                            }
                        }
                        if (!parentIds.isEmpty()) {
                            // 递归获取所有子节点
                            Set<Long> allChildIds = getAllChildIds(parentIds, configTypeDicts, 0);
                            configTypeDicts = configTypeDicts.stream()
                                    .filter(item -> allChildIds.contains(item.getId()))
                                    .collect(Collectors.toList());
                        }else {
                            configTypeDicts = Collections.emptyList();
                        }
                    }

                    //parentId 过滤
                    if (query.getParentId() != null) {
                        configTypeDicts = configTypeDicts.stream()
                                .filter(item -> query.getParentId().equals(item.getParentId()))
                                .collect(Collectors.toList());
                    }

                    //level参数过滤，根据parentId来确定层级
                    if (query.getLevel() != null) {
                        final int _l;
                        if (query.getLevel() < 1) {
                            _l = 1;
                        } else {
                            _l = query.getLevel();
                        }
                        configTypeDicts = configTypeDicts.stream()
                                .filter(dict -> calculateLevel(dict, dicts).equals(_l))
                                .collect(Collectors.toList());
                    }

                    //转VO
                    List<FormFieldDictVO> vos = BeanUtil.copyToList(configTypeDicts, FormFieldDictVO.class);

                    //是否转化成 tree
                    if (Boolean.TRUE.equals(query.getTree())) {
                        vos = buildTree(vos);
                    }
                    data.put(configType, vos);
                } else {
                    //过滤状态 只查显示
                    configTypeDicts = configTypeDicts.stream()
                            .filter(item -> item.getStatus() == 1)
                            .collect(Collectors.toList());

                    //转VO
                    List<FormFieldDictVO> vos = BeanUtil.copyToList(configTypeDicts, FormFieldDictVO.class);
                    data.put(configType, vos);
                }
            }
        }
        return data;
    }

    /**
     * 递归获取所有子节点ID（带递归深度限制）
     */
    private Set<Long> getAllChildIds(Set<Long> parentIds, List<FormFieldDict> allDicts, int depth) {
        // 限制递归深度为10层
        if (depth >= 10) {
            log.error("递归深度已超过10层，请检查数据结构");
            return new HashSet<>();
        }

        Set<Long> result = new HashSet<>(parentIds);

        // 找到直接子节点
        Set<Long> directChildren = allDicts.stream()
                .filter(dict -> parentIds.contains(dict.getParentId()))
                .map(FormFieldDict::getId)
                .collect(Collectors.toSet());

        if (!directChildren.isEmpty()) {
            result.addAll(directChildren);
            result.addAll(getAllChildIds(directChildren, allDicts, depth + 1));
        }
        return result;
    }

    private Integer calculateLevel(FormFieldDict dict, List<FormFieldDict> allDicts) {
        if (dict.getParentId() == null) {
            return 1;
        }

        for (FormFieldDict parent : allDicts) {
            if (parent.getId().equals(dict.getParentId())) {
                return calculateLevel(parent, allDicts) + 1;
            }
        }
        return 1;
    }

    private List<FormFieldDictVO> buildTree(List<FormFieldDictVO> list) {
        Map<Long, FormFieldDictVO> map = list.stream()
                .collect(Collectors.toMap(FormFieldDictVO::getId, v -> v));

        List<FormFieldDictVO> tree = new ArrayList<>();
        for (FormFieldDictVO node : list) {
            if (node.getParentId() == null) {
                tree.add(node);
            } else {
                FormFieldDictVO parent = map.get(node.getParentId());
                if (parent != null) {
                    if (parent.getChildren() == null) {
                        parent.setChildren(new ArrayList<>());
                    }
                    parent.getChildren().add(node);
                }
            }
        }
        return tree;
    }

    public List<FormFieldDictVO> getByIds(List<Long> ids, Integer deleted) {
        Assert.notEmpty(ids, "ids cannot be empty");

        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .in(FormFieldDict::getId, ids);

        if (deleted != null) {
            queryWrapper.eq(FormFieldDict::getDeleted, deleted);
        }

        List<FormFieldDict> dicts = baseMapper.selectList(queryWrapper);
        return BeanUtil.copyToList(dicts, FormFieldDictVO.class);
    }

    public Map<String, List<FormFieldDictVO>> getByCodes(Map<String, Set<String>> q) {
        if (CollUtil.isEmpty(q)) {
            return Collections.emptyMap();
        }
        List<DictCodesDTO> list = new ArrayList<>();
        q.forEach((configType, itemCodes) -> {
            if (CollUtil.isEmpty(itemCodes)) {
                throw new ServiceException("请指定字典项编码！");
            }
            if (StrUtil.isBlank(configType)) {
                throw new ServiceException("请指定字典编码！");
            }
            list.add(new DictCodesDTO(configType, itemCodes));
        });
        List<FormFieldDict> data = baseMapper.getByCodes(list);
        if (CollUtil.isEmpty(data)) {
            return new HashMap<>();
        }
        return BeanUtil.copyToList(data, FormFieldDictVO.class)
                .stream()
                .collect(
                        Collectors.groupingBy(FormFieldDictVO::getConfigType)
                );
    }

    /**
     * 获取删除、禁用时需要检查的Id
     *
     * @param dto dto
     * @return ids
     */
    private Set<Long> getDelCheckIds(FormFieldDictDTO dto) {
        Set<Long> set = new HashSet<>();

        if (dto.getParentId() != null) {
            set.add(dto.getParentId());
        }
        return set;
    }

    private long countByCode(String configType, String code, Long notId) {
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getCode, code)
            .eq(FormFieldDict::getDeleted, 0);

        if (notId != null) {
            queryWrapper.ne(FormFieldDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    private long countByName(String configType, String name, Long notId) {
        LambdaQueryWrapper<FormFieldDict> queryWrapper = new LambdaQueryWrapper<FormFieldDict>()
            .eq(FormFieldDict::getConfigType, configType)
            .eq(FormFieldDict::getName, name)
            .eq(FormFieldDict::getDeleted, 0);

        if (notId != null) {
            queryWrapper.ne(FormFieldDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

}
