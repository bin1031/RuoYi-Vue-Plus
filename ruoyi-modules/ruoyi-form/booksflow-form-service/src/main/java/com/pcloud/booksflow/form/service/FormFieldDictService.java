package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.pcloud.booksflow.form.api.constant.FormFieldDictType;
import com.pcloud.booksflow.form.api.dto.FormFieldDictDTO;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictDifyVo;
import com.pcloud.booksflow.form.api.dto.DictCodesDTO;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDictExample;
import com.pcloud.booksflow.form.mybatis.mapper.FormFieldDictMapperExt;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.common.exceptions.BizException;
import com.pcloud.common.page.PageBeanNew;
import com.pcloud.common.utils.string.StringUtil;
import com.pcloud.universe.commons.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
public class FormFieldDictService {

    @Autowired
    private FormFieldDictMapperExt formFieldDictMapperExt;

    /**
     * 创建新的表单字段配置
     *
     * @param dto 表单字段配置对象
     * @return 创建后的表单字段配置对象
     */
    public Long createOrUpdate(FormFieldDictDTO dto) {
        if (countByCode(dto.getConfigType(), dto.getCode(), dto.getId()) > 0) {
            throw new BizException("已存在相同的编码：" + dto.getCode());
        }
        if (countByName(dto.getConfigType(), dto.getName(), dto.getId()) > 0) {
            throw new BizException("已存在相同的名称：" + dto.getName());
        }
        if (dto.getId() != null && dto.getId().equals(dto.getParentId())) {
            throw new BizException("不能设置自己为父级");
        }
        if (dto.getParentId() != null) {
            FormFieldDict parentE = formFieldDictMapperExt.selectByPrimaryKey(dto.getParentId());
            Assert.notNull(parentE, "无效的 parentId");
            Assert.isTrue(parentE.getConfigType().equals(dto.getConfigType()), "configType 和 parent字典项的 configType不一样");
        }

        //获取关联的Id，在删除时做校验用
        Set<Long> ids = getDelCheckIds(dto);

        if (dto.getId() == null) {
            //新增
            FormFieldDict entity = new FormFieldDict();
            BeanUtil.copyProperties(dto, entity, "otherFields");
            entity.setDeleted(0);
            entity.setCreateTime(new Date());
            entity.setCreatedBy(UserUtils.getUserId());
            if (dto.getOtherFields() != null) {
                entity.setOtherFields(JsonUtils.serialize(dto.getOtherFields()));
            }
            if (!ids.isEmpty()) {
                entity.setCheckIds(StrUtil.join(",", ids));
            } else {
                entity.setCheckIds("");
            }
            formFieldDictMapperExt.insertSelective(entity);
            return entity.getId();
        } else {
            //更新
            FormFieldDict entity = new FormFieldDict();
            BeanUtil.copyProperties(dto, entity, "otherFields");
            entity.setUpdateTime(new Date());
            entity.setUpdatedBy(UserUtils.getUserId());
            if (dto.getOtherFields() != null) {
                entity.setOtherFields(JsonUtils.serialize(dto.getOtherFields()));
            }
            if (!ids.isEmpty()) {
                entity.setCheckIds(StrUtil.join(",", ids));
            } else {
                entity.setCheckIds("");
            }
            formFieldDictMapperExt.updateByPrimaryKeySelective(entity);
            return entity.getId();
        }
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
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria criteria = example.createCriteria().andConfigTypeEqualTo(configType).andDeletedEqualTo(0);
        if (parentId != null) {
            criteria.andParentIdEqualTo(parentId);
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        example.setOrderByClause("sort_order asc,name asc");
        List<FormFieldDict> dicts = formFieldDictMapperExt.selectByExampleWithBLOBs(example);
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
    public PageBeanNew<FormFieldDictVO> page(String configType, String queryStr, Integer status, Integer currentPage, Integer numPerPage) {
        //查询 顶级节点
        FormFieldDictExample example = getTopExample(configType, status);
        int count = (int) formFieldDictMapperExt.countByExampleExt(example, queryStr);
        if (count == 0) {
            return new PageBeanNew<>(currentPage, numPerPage, 0, new ArrayList<>());
        }
        List<FormFieldDict> records = formFieldDictMapperExt.selectByExampleWithPagingBLOBs(example, currentPage * numPerPage, numPerPage, queryStr);
        if (CollUtil.isEmpty(records)) {
            return new PageBeanNew<>(currentPage, numPerPage, 0, new ArrayList<>());
        }
        List<FormFieldDict> all = new ArrayList<>(records);

        //查询 子节点
        List<Long> pIds = records.stream().map(FormFieldDict::getId).collect(Collectors.toList());
        if (!CollUtil.isEmpty(pIds)) {
            all.addAll(findAllChildren(configType, pIds, status, 10));
        }
        //to vo
        List<FormFieldDictVO> vos = BeanUtil.copyToList(all, FormFieldDictVO.class);
        return new PageBeanNew<>(currentPage, numPerPage, count, buildTree(vos));
    }

    /**
     * 递归查询所有子节点
     */
    private List<FormFieldDict> findAllChildren(String configType, List<Long> parentIds, Integer status, int maxLevel) {
        if (parentIds.isEmpty() || maxLevel <= 0) {
            return new ArrayList<>();
        }
        List<FormFieldDict> allChildren = new ArrayList<>();
        List<FormFieldDict> directChildren = formFieldDictMapperExt.selectByExampleWithBLOBs(getFormFieldDictExample(configType, status, parentIds));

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

    private FormFieldDictExample getTopExample(String configType, Integer status) {
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria criteria = example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andParentIdIsNull()
                .andDeletedEqualTo(0);
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        example.setOrderByClause("sort_order asc,name asc");
        return example;
    }

    private FormFieldDictExample getFormFieldDictExample(String configType, Integer status, List<Long> parentIds) {
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria criteria = example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andDeletedEqualTo(0);
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        if (parentIds != null) {
            criteria.andParentIdIn(parentIds);
        }
        example.setOrderByClause("sort_order asc,name asc");
        return example;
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
        entity.setUpdatedBy(UserUtils.getUserId());
        return formFieldDictMapperExt.updateByPrimaryKeySelective(entity);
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
        entity.setUpdatedBy(UserUtils.getUserId());
        FormFieldDictExample example = new FormFieldDictExample();
        example.createCriteria().andConfigTypeEqualTo(configType).andDeletedEqualTo(0);
        return formFieldDictMapperExt.updateByExampleSelective(entity, example);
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
        entity.setUpdatedBy(UserUtils.getUserId());
        return formFieldDictMapperExt.updateByPrimaryKeySelective(entity);
    }


    @Transactional
    public Integer updateStatus(Long id, Integer status) {
        Long userId = UserUtils.getUserId();
        FormFieldDict item = formFieldDictMapperExt.selectByPrimaryKey(id);
        if (item == null) {
            return 0;
        }
        if (item.getDeleted() == 1) {
            throw new BizException("已删除的表单字段配置不能修改状态");
        }
        //如果有子节点，也要全部修改状态
        updateStatusChildren(item.getConfigType(), Collections.singletonList(item.getId()), status, 0, userId);

        FormFieldDict entity = new FormFieldDict();
        entity.setId(id);
        entity.setStatus(status);
        entity.setUpdateTime(new Date());
        entity.setUpdatedBy(userId);
        return formFieldDictMapperExt.updateByPrimaryKeySelective(entity);
    }

    private void updateStatusChildren(String configType, List<Long> pids, Integer status, int depth, Long userId) {
        // 限制递归深度，防止死循环
        if (depth >= 10) {
            throw new BizException("树形层级过深，超过10层，无法继续更新状态");
        }

        // 查找所有直接子节点
        FormFieldDictExample example = new FormFieldDictExample();
        example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andParentIdIn(pids)
                .andStatusEqualTo(status == 0 ? 1 : 0)
                .andDeletedEqualTo(0);
        List<FormFieldDict> children = formFieldDictMapperExt.selectByExample(example);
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
        FormFieldDictExample _example = new FormFieldDictExample();
        _example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andIdIn(_ids);
        int i = formFieldDictMapperExt.updateByExampleSelective(updateEntity, _example);
        log.debug("更新表单字段配置【{}】结果：{}", _ids, i);
        updateStatusChildren(configType, _ids, status, depth + 1, userId);
    }

    /**
     * 检查字段的关联
     *
     * @param id
     */
    private void checkDependent(Long id) {
        FormFieldDictExample example = new FormFieldDictExample();
        example.createCriteria().andParentIdEqualTo(id).andDeletedEqualTo(0);
        List<FormFieldDict> dependentDicts = formFieldDictMapperExt.selectByExample(example);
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
        if (StringUtil.isEmpty(configType)) {
            return new ArrayList<>();
        }
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria criteria = example.createCriteria();
        criteria.andStatusEqualTo(1)
                .andConfigTypeEqualTo(configType)
                .andDeletedEqualTo(0);


        if (CollUtil.isNotEmpty(parentIds)) {

            criteria.andParentIdIn(parentIds);

        }else {
            criteria.andParentIdIsNull();
        }


        example.setOrderByClause("sort_order asc,name asc");
        List<FormFieldDict> dicts = formFieldDictMapperExt.selectByExampleWithBLOBs(example);

        if (dicts == null) {
            return new ArrayList<>();
        }
        List<FormFieldDictDifyVo> vos =  dicts.stream().map(o->{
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
        FormFieldDictExample example = new FormFieldDictExample();
        example.createCriteria()
                .andConfigTypeIn(new ArrayList<>(configTypes))
                .andDeletedEqualTo(0);
        example.setOrderByClause("sort_order asc,name asc");
        List<FormFieldDict> dicts = formFieldDictMapperExt.selectByExampleWithBLOBs(example);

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
//
//                    //fieldCodes 过滤
//                    if (CollUtil.isNotEmpty(query.getFieldCodes())) {
//                        configTypeDicts = configTypeDicts.stream()
//                                .filter(item -> query.getFieldCodes().contains(item.getCode()))
//                                .collect(Collectors.toList());
//                    }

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
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria criteria = example.createCriteria()
                .andIdIn(ids);
        if (deleted != null) {
            criteria.andDeletedEqualTo(deleted);
        }
        List<FormFieldDict> dicts = formFieldDictMapperExt.selectByExampleWithBLOBs(example);

        return BeanUtil.copyToList(dicts, FormFieldDictVO.class);
    }

    public Map<String, List<FormFieldDictVO>> getByCodes(Map<String, Set<String>> q) {
        if (CollUtil.isEmpty(q)) {
            return Collections.emptyMap();
        }
        List<DictCodesDTO> list = new ArrayList<>();
        q.forEach((configType, itemCodes) -> {
            if (CollUtil.isEmpty(itemCodes)) {
                throw new BizException("请指定字典项编码！");
            }
            if (StrUtil.isBlank(configType)) {
                throw new BizException("请指定字典编码！");
            }
            list.add(new DictCodesDTO(configType, itemCodes));
        });
        List<FormFieldDict> data = formFieldDictMapperExt.getByCodes(list);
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
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria ca = example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andCodeEqualTo(code)
                .andDeletedEqualTo(0);
        if (notId != null) {
            ca.andIdNotEqualTo(notId);
        }
        return formFieldDictMapperExt.countByExample(example);
    }

    private long countByName(String configType, String name, Long notId) {
        FormFieldDictExample example = new FormFieldDictExample();
        FormFieldDictExample.Criteria ca = example.createCriteria()
                .andConfigTypeEqualTo(configType)
                .andNameEqualTo(name)
                .andDeletedEqualTo(0);
        if (notId != null) {
            ca.andIdNotEqualTo(notId);
        }
        return formFieldDictMapperExt.countByExample(example);
    }

}