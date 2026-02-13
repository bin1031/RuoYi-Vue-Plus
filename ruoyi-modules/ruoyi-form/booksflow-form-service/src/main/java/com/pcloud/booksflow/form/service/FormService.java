package com.pcloud.booksflow.form.service;

import cn.hutool.core.util.StrUtil;
import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.mybatis.entity.*;
import com.pcloud.booksflow.form.mybatis.mapper.FormMapperExt;
import com.pcloud.booksflow.form.utils.TenantHelper;
import com.pcloud.common.exceptions.BizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Form Service 实现增删改查业务逻辑
 */
@Service
public class FormService {

    @Autowired
    private FormMapperExt formMapperExt;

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
        formMapperExt.insertSelective(form);
        return form;
    }

    /**
     * 根据ID获取表单
     *
     * @param id 表单ID
     * @return 表单对象
     */
    public Form getById(Long id) {
        return formMapperExt.selectByPrimaryKey(id);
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
        formMapperExt.updateByPrimaryKeySelective(form);
        return form;
    }

    /**
     * 删除表单
     *
     * @param id 表单ID
     * @return 删除结果
     */
    public int delete(Long id) {
        return formMapperExt.deleteByPrimaryKey(id);
    }

    /**
     * 获取表单列表
     *
     * @param name 表单名称
     * @return 表单列表
     */
    public List<Form> listByName(String name) {
        FormExample example = new FormExample();
        if (StrUtil.isNotBlank(name)) {
            example.createCriteria()
                    .andNameLike("%" + name + "%");
        }
        return formMapperExt.selectByExample(example);
    }

    public Form getByCode(String formCode) {
        FormExample example = new FormExample();
        example.createCriteria().andCodeEqualTo(formCode);
        return formMapperExt.selectOneByExample(example);
    }

    /**
     * 获取所有表单
     *
     * @return 表单对象
     */
    public List<Form> list() {
        FormExample example = new FormExample();
        return formMapperExt.selectByExample(example);
    }

    private long countByCode(String code, Long notId) {
        FormExample example = new FormExample();
        FormExample.Criteria criteria = example.createCriteria()
                .andCodeEqualTo(code);
        if (notId != null) {
            criteria.andIdNotEqualTo(notId);
        }
        return formMapperExt.countByExample(example);
    }

    private long countByName(String name, Long notId) {
        FormExample example = new FormExample();
        FormExample.Criteria criteria = example.createCriteria()
                .andNameEqualTo(name);
        if (notId != null) {
            criteria.andIdNotEqualTo(notId);
        }
        return formMapperExt.countByExample(example);
    }

}
