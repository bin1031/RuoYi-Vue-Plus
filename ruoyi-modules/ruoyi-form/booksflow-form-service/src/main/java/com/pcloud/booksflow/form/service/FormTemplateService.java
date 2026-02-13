package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.EncryptUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pcloud.booksflow.form.api.dto.FormTemplateDTO;
import com.pcloud.booksflow.form.api.vo.FormTemplateVO;
import com.pcloud.booksflow.form.mybatis.entity.Form;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplate;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateField;
import com.pcloud.booksflow.form.mybatis.mapper.FormTemplateMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.tenant.helper.LoginHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * FormTemplate Service 实现增删改查业务逻辑
 */
@Slf4j
@Service
public class FormTemplateService extends ServiceImpl<FormTemplateMapper, FormTemplate> {

    @Autowired
    private FormTemplateFieldService formTemplateFieldService;
    @Autowired
    private FormService formService;

    /**
     * save表单模板信息
     *
     * @return save后的表单模板对象
     */
    @Transactional
    public FormTemplate saveUpVersion(Long formId, String md5) {
        return create(formId, md5);
    }

    /**
     * save表单模板信息
     *
     * @param template  template
     * @param tplFields tplFields
     * @return save后的表单模板对象
     */
    @Transactional
    public FormTemplate saveUpVersion(Long formId, FormTemplate template, List<FormTemplateField> tplFields) {
        FormTemplateDTO dto = entity2Dto(template, tplFields);
        dto.setFormId(formId);
        return saveUpVersion(dto);
    }

    /**
     * save表单模板信息
     *
     * @param dto save的表单模板对象
     * @return save后的表单模板对象
     */
    @Transactional
    public FormTemplate saveUpVersion(FormTemplateDTO dto) {
        checkDTO(dto.getTemplateFields(), null);
        buildDefValue(dto.getTemplateFields());
        FormTemplate maxVersionEntity = getMaxVersion(dto.getFormId());

        //***** 检验内容是否和最新版一致
        String md5 = EncryptUtils.md5Base64(JsonUtils.toJsonString(dto));
        if (StrUtil.isBlank(md5)) {
            throw new ServiceException("md5生成错误！");
        }
        if (checkContentEncoding(maxVersionEntity, md5)) {
            log.info("表单和上次保存的一致，模板不用更新");
            return maxVersionEntity;
        }
        //***** end 检验内容是否和最新版一致

        FormTemplate entity = create(dto.getFormId(), md5);
        // 保存模板字段配置
        formTemplateFieldService.saveTemplateFields(dto.getTemplateFields(), entity.getId());
        return entity;
    }

    /**
     * 构建部分字段默认值
     *
     * @param templateFields templateFields
     */
    private void buildDefValue(List<FormTemplateDTO.FieldDTO> templateFields) {
        if (templateFields == null) {
            return;
        }
        templateFields.forEach(field -> {
            if (field.getRequired() == null) {
                field.setRequired(false);
            }
            if (field.getShow() == null) {
                field.setShow(false);
            }
            if (field.getLine() == null) {
                field.setLine(0);
            }
            if (field.getEdit() == null) {
                field.setEdit(false);
            }
            // 禁用编辑
            if (field.getEditDisabled() != null && field.getEditDisabled()) {
                field.setEdit(false);
            }
            buildDefValue(field.getChildren());
        });
    }

    /**
     * 校验内容是否和最新版一致
     *
     * @param maxVersionEntity maxVersionEntity
     * @param md5              md5
     * @return boolean
     */
    private boolean checkContentEncoding(FormTemplate maxVersionEntity, String md5) {
        if (maxVersionEntity == null) {
            return false;
        }
        return md5.equals(maxVersionEntity.getContentEncoding());
    }

    private FormTemplate create(Long formId, String md5) {
        if (formId == null) {
            throw new ServiceException("表单ID不能为空");
        }
        FormTemplate entity = new FormTemplate();
        entity.setFormId(formId);
        entity.setContentEncoding(md5);
        FormTemplate maxVersionEntity = getMaxVersion(entity.getFormId());
        Integer maxVersion = maxVersionEntity == null ? null : maxVersionEntity.getVersion();
        if (maxVersion == null) {
            entity.setVersion(1);
        } else {
            entity.setVersion(maxVersion + 1);
        }
        entity.setCreatedBy(LoginHelper.getUserId());
        entity.setId(null);
        // 保存
        baseMapper.insert(entity);
        return entity;
    }

    /**
     * 根据ID获取表单模板
     *
     * @param id 表单模板ID
     * @return 表单模板对象
     */
    public FormTemplateVO getVOById(Long id, Boolean show, Boolean tree) {
        FormTemplate template = baseMapper.selectById(id);
        return entity2VO(template, show, tree);
    }

    /**
     * 查询相同formId下的最新的form模板
     *
     * @return 表单模板列表
     */
    public FormTemplateVO getVOMaxVersion(Long formId, Boolean show, Boolean tree) {
        return getVOMaxVersion(formService.getById(formId), show, tree);
    }

    /**
     * 查询相同formId下的最新的form模板
     *
     * @return 表单模板列表
     */
    public FormTemplateVO getVOMaxVersion(String formCode, Boolean show, Boolean tree) {
        return getVOMaxVersion(formService.getByCode(formCode), show, tree);
    }

    public FormTemplate getMaxVersion(Long formId) {
        LambdaQueryWrapper<FormTemplate> queryWrapper = new LambdaQueryWrapper<FormTemplate>()
            .eq(FormTemplate::getFormId, formId)
            .orderByDesc(FormTemplate::getVersion);

        List<FormTemplate> templates = baseMapper.selectList(queryWrapper);
        if (templates.isEmpty()) {
            return null;
        } else {
            return templates.get(0);
        }
    }

    /**
     * 查询最小版本号表单
     *
     * @param formId formId
     * @return 表单
     */
    public FormTemplate getMinVersion(Long formId) {
        LambdaQueryWrapper<FormTemplate> queryWrapper = new LambdaQueryWrapper<FormTemplate>()
            .eq(FormTemplate::getFormId, formId)
            .orderByAsc(FormTemplate::getVersion);

        List<FormTemplate> templates = baseMapper.selectList(queryWrapper);
        if (templates.isEmpty()) {
            return null;
        } else {
            return templates.get(0);
        }
    }

    private FormTemplateDTO entity2Dto(FormTemplate template, List<FormTemplateField> fields) {
        FormTemplateDTO dto = BeanUtil.copyProperties(template, FormTemplateDTO.class);
        List<FormTemplateDTO.FieldDTO> fieldDTOS = fields.stream().map(field -> {
            FormTemplateDTO.FieldDTO fieldDTO = new FormTemplateDTO.FieldDTO();
            BeanUtil.copyProperties(field, fieldDTO, "ext");
            if (field.getExt() != null && !"{}".equals(field.getExt())) {
                fieldDTO.setExt(BeanUtil.copyProperties(field.getExt(), FormTemplateDTO.ExtDTO.class));
            }
            return fieldDTO;
        }).collect(Collectors.toList());
        dto.setTemplateFields(fieldDTOS);
        return dto;
    }

    private FormTemplateVO entity2VO(FormTemplate template, Boolean show, Boolean tree) {
        if (template == null) {
            return null;
        }
        Form form = formService.getById(template.getFormId());
        List<FormTemplateField> fields = formTemplateFieldService.getByTemplateId(template.getId(), show);
        if (CollUtil.isEmpty(fields)) {
            return null;
        }
        List<FormTemplateVO.FieldVO> templateFields = fields.stream().map(field -> {
            FormTemplateVO.FieldVO fvo = new FormTemplateVO.FieldVO();
            BeanUtil.copyProperties(field, fvo, "ext");
            fvo.setExt(JsonUtils.parseObject(field.getExt(), FormTemplateVO.ExtVO.class));
            return fvo;
        }).collect(Collectors.toList());

        FormTemplateVO vo = new FormTemplateVO();
        vo.setId(template.getId());
        vo.setFormId(form.getId());
        vo.setFormName(form.getName());
        vo.setVersion(template.getVersion());
        if (tree != null && tree) {
            vo.setTemplateFields(buildTree(templateFields));
        } else {
            vo.setTemplateFields(templateFields);
        }
        return vo;
    }

    public List<FormTemplate> list() {
        return baseMapper.selectList(null);
    }

    private List<FormTemplateVO.FieldVO> buildTree(List<FormTemplateVO.FieldVO> list) {
        if (CollUtil.isEmpty(list)) {
            return new ArrayList<>();
        }
        Map<Long, FormTemplateVO.FieldVO> map = list.stream()
            .collect(Collectors.toMap(FormTemplateVO.FieldVO::getId, v -> v));

        List<FormTemplateVO.FieldVO> tree = new ArrayList<>();
        for (FormTemplateVO.FieldVO node : list) {
            if (node.getParentId() == null) {
                tree.add(node);
            } else {
                FormTemplateVO.FieldVO parent = map.get(node.getParentId());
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

    /**
     * 同一表单中不能有重复的字段
     *
     * @param templateFields templateFields
     */
    private void checkDTO(List<FormTemplateDTO.FieldDTO> templateFields, Set<String> fieldCodes) {
        if (templateFields == null) {
            return;
        }
        if (fieldCodes == null) {
            fieldCodes = new HashSet<>();
        }
        for (FormTemplateDTO.FieldDTO field : templateFields) {
            if (!fieldCodes.add(field.getCode())) {
                throw new ServiceException("字段编码不能重复: " + field.getCode());
            }
            if (CollUtil.isNotEmpty(field.getChildren())) {
                if (!formTemplateFieldService.isGroup(field.getType())) {
                    throw new ServiceException("字段类型不支持children有值，字段类型错误：" + field.getType());
                }
                checkDTO(field.getChildren(), fieldCodes);
            }
        }
    }

    private FormTemplateVO getVOMaxVersion(Form form, Boolean show, Boolean tree) {
        if (form == null) {
            return null;
        }
        FormTemplate maxVEntity = getMaxVersion(form.getId());
        if (maxVEntity == null) {
            FormTemplateVO vo = new FormTemplateVO();
            vo.setFormId(form.getId());
            vo.setFormName(form.getName());
            return vo;
        }
        return entity2VO(maxVEntity, show, tree);
    }

    /**
     * 同步表单信息
     *
     * @param dto    dto
     * @param entity entity
     */
    /*private void feignWorkFlowSyncForm(FormTemplateDTO dto, FormTemplate entity) {
        log.info("feignWorkFlowSyncForm 开始同步表单信息：{}", dto.getFormId());
        Long tenantId = LoginHelper.getTenantId();
        Form form = formService.getById(dto.getFormId());
        // 转换表单字段、并过滤隐藏字段
        List<SyncFormFieldRequest> list = convertToSyncFormFieldRequests(dto.getTemplateFields());

        SyncFormRequest data = SyncFormRequest.builder()
                .formCode(form.getCode())
                .formName(form.getName())
                .formTemplateId(entity.getId())
                .formVersion(entity.getVersion())
                .agentId(tenantId)
                .fields(list)
                .build();
        log.info("feignWorkFlowSyncForm 请求参数：{}", JsonUtils.serialize(data));
        ResponseDto<?> responseDto = booksFlowWorkflowService.syncFormFields(data);
        log.info("feignWorkFlowSyncForm 结束同步表单信息：{}，{}", form.getCode(), responseDto);
    }*/

    /**
     * 递归转换表单字段为同步请求对象，支持多层级结构
     * 滤隐藏字段
     *
     * @param fields 表单字段列表
     * @return 同步请求对象列表
     */
    private List<Object> convertToSyncFormFieldRequests(List<FormTemplateDTO.FieldDTO> fields) {
        if (fields == null || fields.isEmpty()) {
            return new ArrayList<>();
        }

        return fields.stream()
            .map(this::convertToSyncFormFieldRequest)
            .filter(Objects::nonNull)
            .collect(Collectors.toList());
    }

    /**
     * 递归转换单个表单字段为同步请求对象，支持多层级结构
     *
     * @param field 表单字段
     * @return 同步请求对象
     */
    private Object convertToSyncFormFieldRequest(FormTemplateDTO.FieldDTO field) {
        if (field == null) {
            return null;
        }
        // 过滤隐藏字段
        if (field.getShow() != null && !field.getShow()) {
            return null;
        }
        // 简化返回对象，避免依赖外部类
        Map<String, Object> result = new HashMap<>();
        result.put("show", field.getShow());
        result.put("edit", field.getEdit());
        result.put("fieldCode", field.getCode());
        result.put("fieldName", field.getShowTitle());
        result.put("sortOrder", field.getSortOrder());
        result.put("children", convertToSyncFormFieldRequests(field.getChildren()));
        return result;
    }

    /*private void feignUserSyncForm(Long formId) {
        if (formId == null) {
            return;
        }
        if(dataPermissionFeignClient == null){
            log.error("permissionFeignClient is null");
            return;
        }
        log.info("feignUserSyncForm 开始同步表单信息：{}", formId);
        Long tenantId = LoginHelper.getTenantId();
        Form form = formService.getById(formId);
        Boolean b = dataPermissionFeignClient.syncUserDataPermissions(form.getCode(), "booksflow", tenantId);
        log.info("feignUserSyncForm 结束同步表单信息：{}，{}", form.getCode(), b);
    }*/
}
