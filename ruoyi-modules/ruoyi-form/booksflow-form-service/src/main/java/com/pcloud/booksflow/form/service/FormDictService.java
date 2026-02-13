package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pcloud.booksflow.form.api.dto.FormDictDTO;
import com.pcloud.booksflow.form.mybatis.entity.FormDict;
import com.pcloud.booksflow.form.mybatis.entity.FormDictExample;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.mybatis.mapper.FormDictMapper;
import com.pcloud.booksflow.form.mybatis.mapper.FormFieldDictMapper;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.common.exceptions.BizException;
import com.pcloud.common.page.PageBeanNew;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * FormDict Service 实现增删改查业务逻辑
 */
@Slf4j
@Service
public class FormDictService extends ServiceImpl<FormDictMapper, FormDict> {

    @Autowired
    private FormFieldDictService formFieldDictService;

    /**
     * 创建或更新表单字典
     *
     * @param dto 表单字典DTO对象
     * @return 表单字典ID
     */
    public Long createOrUpdate(FormDictDTO dto) {
        // 检查code是否已存在（排除自己）
        if (countByCode(dto.getCode(), dto.getId()) > 0) {
            throw new ServiceException("编码已存在: " + dto.getCode());
        }
        if (countByName(dto.getName(), dto.getId()) > 0) {
            throw new ServiceException("名称已存在: " + dto.getName());
        }

        if (dto.getId() == null) {
            // 创建新的表单字典
            FormDict entity = new FormDict();
            BeanUtil.copyProperties(dto, entity);
            entity.setDeleted(0);
            entity.setCreatedBy(UserUtils.getUserId());
            entity.setCreateTime(new Date());
            baseMapper.insertSelective(entity);
            return entity.getId();
        } else {
            // 更新现有的表单字典
            FormDict entity = new FormDict();
            BeanUtil.copyProperties(dto, entity);
            entity.setId(dto.getId());
            entity.setUpdatedBy(UserUtils.getUserId());
            entity.setUpdateTime(new Date());
            baseMapper.updateByPrimaryKeySelective(entity);
            return entity.getId();
        }
    }

    /**
     * 根据ID获取表单字典
     *
     * @param id 表单字典ID
     * @return 表单字典对象
     */
    public FormDict getById(Long id) {
        return baseMapper.selectById(id);
    }

    /**
     * 删除表单字典(软删除)
     *
     * @param id 表单字典ID
     * @return 删除结果
     */
    @Transactional
    public int delete(Long id) {
        FormDict dict = getById(id);
        if (dict == null) {
            return 0;
        }
        //级联删除
        int dCount = formFieldDictService.deleteByConfigType(dict.getCode());
        log.info("级联删除字典数量: {} {}", dict.getCode(), dCount);

        FormDict entity = new FormDict();
        entity.setId(id);
        entity.setDeleted(1);
        entity.setUpdatedBy(UserUtils.getUserId());
        entity.setUpdateTime(new Date());
        return baseMapper.updateById(entity);
    }

    /**
     * 获取表单字典列表
     *
     * @param name 表单字典名称
     * @return 表单字典列表
     */
    public List<FormDict> listByName(String name) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getDeleted, 0);
        if (name != null && !name.isEmpty()) {
            queryWrapper.likeRight(FormDict::getName, name);
        }
        return baseMapper.selectList(queryWrapper);
    }

    /**
     * 获取表单字典列表（分页）
     *
     * @param name        表单字典名称
     * @param code        表单字典编码
     * @param currentPage 当前页码
     * @param numPerPage  每页数量
     * @return 分页结果
     */
    public PageBeanNew<FormDict> listByNameAndCode(String name, String code, Integer currentPage, Integer numPerPage) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getDeleted, 0)
            .orderByDesc(FormDict::getId);

        if (StrUtil.isNotBlank(name)) {
            queryWrapper.like(FormDict::getName, name);
        }

        if (StrUtil.isNotBlank(code)) {
            queryWrapper.like(FormDict::getCode, code);
        }

        Page<FormDict> page = new Page<>(currentPage, numPerPage);
        Page<FormDict> result = baseMapper.selectPage(page, queryWrapper);
        return new PageBeanNew<>(currentPage, numPerPage, (int) result.getTotal(), result.getRecords());
    }

    /**
     * 根据编码获取表单字典count
     *
     * @param code  表单字典编码
     * @param notId notId
     * @return 表单字典对象
     */
    private long countByCode(String code, Long notId) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getCode, code)
            .eq(FormDict::getDeleted, 0);
        if (notId != null) {
            queryWrapper.ne(FormDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    private long countByName(String name, Long notId) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getName, name)
            .eq(FormDict::getDeleted, 0);
        if (notId != null) {
            queryWrapper.ne(FormDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    public List<FormDict> list(List<String> configTypes) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .in(FormDict::getCode, configTypes)
            .eq(FormDict::getDeleted, 0);
        return baseMapper.selectList(queryWrapper);
    }

    @Transactional
    public int create(List<FormDict> dicts) {
        for (FormDict dict : dicts) {
            dict.setId(null);
        }
        return baseMapper.insertBatchSomeColumn(dicts);
    }

    /**
     * 获取 codes 中，不在当前租户中表单字典中的 code
     * @param codes codes
     * @return code
     */
    public Set<String> getNotExistConfigCode(Set<String> codes) {
        if(codes == null || codes.isEmpty()){
            return new HashSet<>();
        }
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .in(FormDict::getCode, new ArrayList<>(codes))
            .eq(FormDict::getDeleted, 0);
        List<FormDict> list = baseMapper.selectList(queryWrapper);
        if (list.isEmpty()) {
            return codes;
        }
        Set<String> notExistCodes = new HashSet<>();
        Set<String> existCodes = list.stream().map(FormDict::getCode).collect(Collectors.toSet());
        for (String code : codes) {
            if (!existCodes.contains(code)) {
                notExistCodes.add(code);
            }
        }
        return notExistCodes;
    }
}
