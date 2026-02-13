package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.pcloud.booksflow.form.api.constant.FormTemplateFieldType;
import com.pcloud.booksflow.form.api.dto.FormTemplateDTO;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateField;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateFieldExample;
import com.pcloud.booksflow.form.mybatis.mapper.FormTemplateFieldMapperExt;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.universe.commons.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * FormTemplateField Service 实现增删改查业务逻辑
 */
@Service
@Slf4j
public class FormTemplateFieldService {

    @Autowired
    private FormTemplateFieldMapperExt formTemplateFieldMapperExt;

    /**
     * 创建新的表单模板字段
     *
     * @param formTemplateField 表单模板字段对象
     * @return 创建后的表单模板字段对象
     */
    public FormTemplateField create(FormTemplateField formTemplateField) {
        formTemplateFieldMapperExt.insertSelective(formTemplateField);
        return formTemplateField;
    }

    /**
     * 保存模板字段配置，newFields 按照 templateId分组 转成DTO
     *
     * @param dtos       表单模板字段DTO
     * @param templateId 模板ID
     */
    @Transactional
    public void saveTemplateFields(List<FormTemplateDTO.FieldDTO> dtos, Long templateId) {
        // 添加新的字段配置
        List<FormTemplateField> fields = new ArrayList<>();
        Date date = new Date();
        Long userId = UserUtils.getUserId();
        for (FormTemplateDTO.FieldDTO item : dtos) {
            if (isGroup(item.getType())) {
                FormTemplateField fieldGroup = dto2Entity(templateId, item, userId, date);
                //保存分组
                formTemplateFieldMapperExt.insert(fieldGroup);
                if (CollUtil.isNotEmpty(item.getChildren())) {
                    List<FormTemplateField> _fields = item.getChildren().stream()
                            .map(item1 -> {
                                FormTemplateField entity = dto2Entity(templateId, item1, userId, date);
                                entity.setParentId(fieldGroup.getId());
                                return entity;
                            })
                            .collect(Collectors.toList());
                    //保存分组下字段
                    formTemplateFieldMapperExt.batchInsert(_fields);
                }
            } else {
                fields.add(dto2Entity(templateId, item, userId, date));
            }
        }

        if (!fields.isEmpty()) {
            formTemplateFieldMapperExt.batchInsert(fields);
        }
    }

    public boolean isGroup(String str) {
        return FormTemplateFieldType.group.equals(FormTemplateFieldType.getByName(str)) || FormTemplateFieldType.table.equals(FormTemplateFieldType.getByName(str));
    }

    private FormTemplateField dto2Entity(Long templateId, FormTemplateDTO.FieldDTO item, Long userId, Date date) {
        FormTemplateField field = BeanUtil.copyProperties(item, FormTemplateField.class, "ext");
        field.setId(null);
        field.setTemplateId(templateId);
        String ext = JsonUtils.serialize(item.getExt());
        if (ext == null) {
            field.setExt("{}");
        } else {
            field.setExt(ext);
        }
        field.setCreatedBy(userId);
        field.setCreateTime(date);
        if (field.getSortOrder() == null) {
            field.setSortOrder(999);
        }
        return field;
    }

    /**
     * 根据ID获取表单模板字段
     *
     * @param id 表单模板字段ID
     * @return 表单模板字段对象
     */
    public FormTemplateField getById(Long id) {
        return formTemplateFieldMapperExt.selectByPrimaryKey(id);
    }

    /**
     * 根据模板ID获取表单模板字段列表
     *
     * @param templateId 模板ID
     * @param show       show
     * @return 表单模板字段列表
     */
    public List<FormTemplateField> getByTemplateId(Long templateId, Boolean show) {
        FormTemplateFieldExample example = new FormTemplateFieldExample();
        FormTemplateFieldExample.Criteria criteria = example.createCriteria().andTemplateIdEqualTo(templateId);
        if (show != null) {
            criteria.andShowEqualTo(show);
        }
        example.setOrderByClause("sort_order asc,id asc");
        return formTemplateFieldMapperExt.selectByExampleWithBLOBs(example);
    }

    /**
     * 更新表单模板字段信息
     *
     * @param id                表单模板字段ID
     * @param formTemplateField 更新的表单模板字段对象
     * @return 更新后的表单模板字段对象
     */
    public int update(Long id, FormTemplateField formTemplateField) {
        formTemplateField.setId(id);
        formTemplateField.setUpdatedBy(UserUtils.getUserId());
        formTemplateField.setCreateTime(new Date());
        return formTemplateFieldMapperExt.updateByPrimaryKeySelective(formTemplateField);
    }

    /**
     * 删除表单模板字段
     *
     * @param id 表单模板字段ID
     * @return 删除结果
     */
    public int delete(Long id) {
        return formTemplateFieldMapperExt.deleteByPrimaryKey(id);
    }


    public List<FormTemplateField> list() {
        FormTemplateFieldExample example = new FormTemplateFieldExample();
        return formTemplateFieldMapperExt.selectByExampleWithBLOBs(example);
    }

    @Transactional
    public void saveTemplateFields(List<FormTemplateField> newFields) {
        Map<Long, List<FormTemplateField>> map = newFields.stream().collect(Collectors.groupingBy(FormTemplateField::getTemplateId));
        map.forEach((templateId, fields) -> {
            log.info("初始化表单 {} 中", templateId);
            saveTemplateFields(buildTree(fields), templateId);
            log.info("初始化表单 {} 完成", templateId);
        });
    }

    private FormTemplateDTO.FieldDTO entity2Dto(FormTemplateField item) {
        FormTemplateDTO.FieldDTO dto = BeanUtil.copyProperties(item, FormTemplateDTO.FieldDTO.class, "ext");
        if (StrUtil.isNotBlank(item.getExt())) {
            dto.setExt(JsonUtils.parse(item.getExt(), FormTemplateDTO.ExtDTO.class));
        }
        // 初始化children列表以避免空指针异常
        dto.setChildren(new ArrayList<>());
        return dto;
    }

    private List<FormTemplateDTO.FieldDTO> buildTree(List<FormTemplateField> list) {
        if (CollUtil.isEmpty(list)) {
            return new ArrayList<>();
        }
        // 将FormTemplateField转换为FormTemplateDTO.FieldDTO
        Map<Long, FormTemplateDTO.FieldDTO> dtoMap = list.stream()
                .collect(Collectors.toMap(
                        FormTemplateField::getId,
                        this::entity2Dto,
                        (existing, replacement) -> existing));

        // 构建树形结构
        List<FormTemplateDTO.FieldDTO> rootNodes = new ArrayList<>();

        for (FormTemplateField field : list) {
            FormTemplateDTO.FieldDTO dto = dtoMap.get(field.getId());
            Long parentId = field.getParentId();

            if (parentId == null || parentId <= 0) {
                // 如果没有父节点，则为根节点
                rootNodes.add(dto);
            } else {
                // 查找父节点并添加到其children中
                FormTemplateDTO.FieldDTO parentDto = dtoMap.get(parentId);
                if (parentDto != null) {
                    if (parentDto.getChildren() == null) {
                        parentDto.setChildren(new ArrayList<>());
                    }
                    parentDto.getChildren().add(dto);
                }
            }
        }
        return rootNodes;
    }

}