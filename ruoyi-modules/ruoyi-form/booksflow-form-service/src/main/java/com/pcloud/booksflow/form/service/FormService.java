package com.pcloud.booksflow.form.service;

import cn.hutool.core.util.StrUtil;
import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.mybatis.entity.*;
import com.pcloud.booksflow.form.mybatis.mapper.FormMapper;
import com.pcloud.booksflow.form.utils.TenantHelper;
import org.dromara.common.core.exception.ServiceException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Form Service 实现增删改查业务逻辑
 */
@Service
public class FormService extends ServiceImpl<FormMapper, Form> {



    /**
     * 创建表单
     *
     * @param form 表单对象
     * @return 创建后的表单对象
     */
    public Form create(Form form) {
        // 检查code是否已存在（排除自己）
        if (countByCode(form.getCode(), null) > 0) {
            throw new ServiceException("编码已存在: " + form.getCode());
        }
        if (countByName(form.getName(), null) > 0) {
            throw new ServiceException("名称已存在: " + form.getName());
        }
        form.setId(null);
        baseMapper.insert(form);
        return form;
    }

    /**
     * 根据ID获取表单
     *
     * @param id 表单ID
     * @return 表单对象
     */
    public Form getById(Long id) {
        return baseMapper.selectById(id);
    }

    /**
     * 更新表单信息
     *
     * @param id   表单ID
     * @param form 更新的表单对象
     * @return 更新后的表单对象
     */
    public Form update(Long id, Form form) {
        // 检查code是否已存在（排除自己）
        if (countByCode(form.getCode(), id) > 0) {
            throw new ServiceException("编码已存在: " + form.getCode());
        }
        if (countByName(form.getName(), id) > 0) {
            throw new ServiceException("名称已存在: " + form.getName());
        }
        form.setId(id);
        baseMapper.updateById(form);
        return form;
    }

    /**
     * 删除表单
     *
     * @param id 表单ID
     * @return 删除结果
     */
    public int delete(Long id) {
        return baseMapper.deleteById(id);
    }

    /**
     * 获取表单列表
     *
     * @param name 表单名称
     * @return 表单列表
     */
    public List<Form> listByName(String name) {
        LambdaQueryWrapper<Form> queryWrapper = new LambdaQueryWrapper<>();
        if (StrUtil.isNotBlank(name)) {
            queryWrapper.like(Form::getName, name);
        }
        return baseMapper.selectList(queryWrapper);
    }

    public Form getByCode(String formCode) {
        LambdaQueryWrapper<Form> queryWrapper = new LambdaQueryWrapper<Form>()
            .eq(Form::getCode, formCode);
        return baseMapper.selectOne(queryWrapper);
    }

    /**
     * 获取所有表单
     *
     * @return 表单对象
     */
    public List<Form> list() {
        return baseMapper.selectList(null);
    }

    private long countByCode(String code, Long notId) {
        LambdaQueryWrapper<Form> queryWrapper = new LambdaQueryWrapper<Form>()
            .eq(Form::getCode, code);
        if (notId != null) {
            queryWrapper.ne(Form::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    private long countByName(String name, Long notId) {
        LambdaQueryWrapper<Form> queryWrapper = new LambdaQueryWrapper<Form>()
            .eq(Form::getName, name);
        if (notId != null) {
            queryWrapper.ne(Form::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

}
