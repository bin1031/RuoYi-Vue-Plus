package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.mybatis.entity.Form;
import com.pcloud.booksflow.form.mybatis.entity.FormDict;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplate;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateField;
import com.pcloud.booksflow.form.utils.TenantHelper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 租户初始化服务类
 * 处理租户首次进入系统时的初始化操作
 */
@Service
@Slf4j
public class TenantInitializationService {

    @Autowired
    private FormDictService formDictService;

    @Autowired
    private FormService formService;

    @Autowired
    private FormTemplateService formTemplateService;

    @Autowired
    private FormTemplateFieldService formTemplateFieldService;

    @Autowired
    private TenantInitStatusService tenantInitStatusService;

    @Autowired
    @Lazy
    private TenantInitializationService tenantInitializationService;

    private final static String TenantInitializationKey = "init_tenant_uuid:%s";

    //TODO 后续改到动态配置那里
    public final static List<String> TplConfigTypes = new ArrayList<>(Arrays.asList("expenseSubject", "contactUnit", "writingType", "warehouse"));

    /**
     * 检查并初始化租户数据
     * 如果租户还没有任何表单数据，则进行初始化
     *
     * @return 是否执行了初始化操作
     */
    public boolean initializeTenant(Long tenantId) {
        //****** 校验 *****
        Assert.notNull(tenantId, "租户ID不能为空");
        // 检查租户是否已初始化
        if (tenantInitStatusService.isTenantInitialized(tenantId)) {
            log.info("租户 {} 已初始化，无需重复初始化", tenantId);
            return false;
        }
        //dynamic
        List<Form> checkDb = TenantHelper.dynamic(tenantId + "", () -> formService.list());
        if (!checkDb.isEmpty()) {
            log.info("租户 {} db中已初始化，无需重复初始化", tenantId);
            return false;
        }
        boolean set = RedisUtils.setObjectIfAbsent(String.format(TenantInitializationKey, tenantId), "", Duration.ofSeconds(20L));
        if (!set) {
            log.warn("租户 {} 初始化中，redis有key，无需重复初始化", tenantId);
            return false;
        }

        //****** 查询模板数据 *****
        List<FormDict> dicts = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formDictService.list(TplConfigTypes));
        List<Form> forms = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formService.list());
        List<FormTemplate> formTemplates = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formTemplateService.list());
        List<FormTemplateField> formTemplateFields = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formTemplateFieldService.list());
        //****** 保存 *****
        try {
            TenantHelper.dynamic(tenantId + "", () -> tenantInitializationService.dbInitForm(tenantId, forms, formTemplates, formTemplateFields, dicts));
        } finally {
            //TODO 删除时候判断是不是同uuid的 key
            RedisUtils.deleteObject(String.format(TenantInitializationKey, tenantId));
        }
        return true;
    }

    /**
     * 为租户 初始化表单、字典数据
     */
    @Transactional
    public void dbInitForm(Long tenantId, List<Form> forms, List<FormTemplate> formTemplates, List<FormTemplateField> formTemplateFields, List<FormDict> dicts) {
        log.info("开始为租户 {} 初始化表单、字典数据", tenantId);
        dbInitForm(forms, formTemplates, formTemplateFields);
        dbInitDict(dicts);
        //标记为已初始化
        tenantInitStatusService.markAsInitialized(tenantId);
        log.info("租户 {} 表单、字典数据初始化完成", tenantId);
    }

    @Transactional
    public void dbInitDict(List<FormDict> dicts) {
        int i = formDictService.create(dicts);
        log.info("创建完成 {} 个字典数据", i);
    }

    @Transactional
    public void dbInitForm(List<Form> forms, List<FormTemplate> formTemplates, List<FormTemplateField> formTemplateFields) {
        Map<Long, Long> formIdMapping = new HashMap<>();
        List<Form> newForms = forms.stream().map(form -> {
            Form newForm = new Form();
            BeanUtil.copyProperties(form, newForm);
            newForm.setId(null);
            return formService.create(newForm);
        }).collect(Collectors.toList());

        // 建立原ID与新ID的映射关系
        for (int i = 0; i < forms.size(); i++) {
            formIdMapping.put(forms.get(i).getId(), newForms.get(i).getId());
        }

        // 保存表单模板数据
        Map<Long, Long> templateIdMapping = new HashMap<>();
        // 按formId分组，获取每个formId下版本最大的模板
        Map<Long, List<FormTemplate>> formTemplatesGroupedByFormId = formTemplates.stream()
            .collect(Collectors.groupingBy(FormTemplate::getFormId));

        for (Map.Entry<Long, List<FormTemplate>> entry : formTemplatesGroupedByFormId.entrySet()) {
            // 获取当前formId下版本最大的模板
            FormTemplate maxVersionTemplate = entry.getValue().stream()
                .max(Comparator.comparingInt(FormTemplate::getVersion))
                .orElse(null);

            if (maxVersionTemplate != null) {
                Long newFormId = formIdMapping.get(maxVersionTemplate.getFormId());
                if (newFormId != null) {
                    FormTemplate createdTemplate = formTemplateService.saveUpVersion(newFormId, null);
                    templateIdMapping.put(maxVersionTemplate.getId(), createdTemplate.getId());
                }
            }
        }

        List<FormTemplateField> newFields = new ArrayList<>();
        //保存表单模板字段数据
        for (FormTemplateField field : formTemplateFields) {
            // 替换templateId为新创建的templateId
            Long newTemplateId = templateIdMapping.get(field.getTemplateId());
            if (newTemplateId != null) {
                FormTemplateField newField = new FormTemplateField();
                BeanUtil.copyProperties(field, newField);
                newField.setTemplateId(newTemplateId);
//                newField.setId(null);
                newFields.add(newField);
            }
        }
        if (!newFields.isEmpty()) {
            formTemplateFieldService.saveTemplateFields(newFields);
        }
    }


    /**
     * 复制模板到指定出版社
     *
     * @param sourceTenantId sourceTenantId
     * @param targetTenantId targetTenantId
     * @return b
     */
    public Boolean copyForm(Long sourceTenantId, Long targetTenantId) {
        //****** 查询模板数据 *****
        List<Form> forms = TenantHelper.dynamic(sourceTenantId + "", () -> formService.list());
        List<FormTemplate> formTemplates = TenantHelper.dynamic(sourceTenantId + "", () -> formTemplateService.list());
        List<FormTemplateField> formTemplateFields = TenantHelper.dynamic(sourceTenantId + "", () -> formTemplateFieldService.list());
        //****** 保存 *****
        TenantHelper.dynamic(targetTenantId + "", () -> tenantInitializationService.dbInitForm(forms, formTemplates, formTemplateFields));
        return true;
    }

    public Boolean copyDict(Long sourceTenantId, Long targetTenantId, List<String> configTypes) {
        if (configTypes == null || configTypes.isEmpty()) {
            return true;
        }
        List<FormDict> dicts = TenantHelper.dynamic(sourceTenantId + "", () -> formDictService.list(configTypes));
        //****** 保存 *****
        TenantHelper.dynamic(targetTenantId + "", () -> tenantInitializationService.dbInitDict(dicts));
        return true;
    }

}
