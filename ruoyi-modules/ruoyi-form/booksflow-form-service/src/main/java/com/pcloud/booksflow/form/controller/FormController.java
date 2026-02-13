package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.mybatis.entity.Form;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplate;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateField;
import com.pcloud.booksflow.form.service.FormService;
import com.pcloud.booksflow.form.service.FormTemplateFieldService;
import com.pcloud.booksflow.form.service.FormTemplateService;
import com.pcloud.booksflow.form.service.TenantInitializationService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.common.dto.ResponseDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Form Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@Slf4j
@Api(tags = "表单")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form")
public class FormController {

    @Autowired
    private FormService formService;

    @Autowired
    private FormTemplateService formTemplateService;

    @Autowired
    private FormTemplateFieldService formTemplateFieldService;

    @Autowired
    private TenantInitializationService tenantInitializationService;

    /**
     * 后端自用-勿动！！！-设置成模板
     */
    @ApiOperation(value = "后端自用-勿动！！！-设置成模板")
    @PostMapping("/copy")
    public Boolean copy(@RequestParam Long sourceTenantId, @RequestParam(required = false) Long targetTenantId) {
        Long targetId;
        if (targetTenantId == null) {
            targetId = Long.parseLong(BaseConstant.TplTenantId);
        } else {
            targetId = targetTenantId;
        }
        return tenantInitializationService.copyForm(sourceTenantId, targetId);
    }


    /**
     * 重置,恢复
     */
    @ApiOperation(value = "重置表单")
    @GetMapping("/reset")
    public ResponseDto<Long> reset(@RequestParam Long formId) {
        //查询模板中最大版本号的模板数据，根据这个数据还原
        Form _formOld = formService.getById(formId);
        if (_formOld == null) {
            return new ResponseDto<>(null);
        }
        Form _formTpl = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formService.getByCode(_formOld.getCode()));
        if (_formTpl == null) {
            return new ResponseDto<>(null);
        }
        FormTemplate maxTemplate = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formTemplateService.getMaxVersion(_formTpl.getId()));
        if (maxTemplate == null) {
            return new ResponseDto<>(null);
        }
        List<FormTemplateField> tplFields = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formTemplateFieldService.getByTemplateId(maxTemplate.getId(), null));
        FormTemplate newTemplate = formTemplateService.saveUpVersion(formId, maxTemplate, tplFields);
        return new ResponseDto<>(newTemplate.getId());
    }

    /**
     * 创建表单
     *
     * @param form 表单对象
     * @return 创建后的表单对象
     */
    @PostMapping("/create")
    public ResponseDto<Form> create(@RequestBody Form form) {
        return new ResponseDto<>(formService.create(form));
    }

    /**
     * 根据ID获取表单
     *
     * @param id 表单ID
     * @return 表单对象
     */
    @GetMapping("/get")
    public ResponseDto<Form> getById(@RequestParam Long id) {
        return new ResponseDto<>(formService.getById(id));
    }

    /**
     * 更新表单信息
     *
     * @param id   表单ID
     * @param form 更新的表单对象
     * @return 更新后的表单对象
     */
    @PostMapping("/update")
    public ResponseDto<Form> update(@RequestParam Long id, @RequestBody Form form) {
        return new ResponseDto<>(formService.update(id, form));
    }

    /**
     * 删除表单
     *
     * @param id 表单ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    public ResponseDto<Integer> delete(@RequestParam Long id) {
        return new ResponseDto<>(formService.delete(id));
    }

    /**
     * 获取表单列表
     *
     * @param name 表单名称
     * @return 表单列表
     */
    @GetMapping("/list")
    public ResponseDto<List<Form>> listByName(@RequestParam(required = false) String name) {
        Long tenantId = UserUtils.getTenantId();
        boolean b = tenantInitializationService.initializeTenant(tenantId);
        log.info("初始化结果：{} {}", tenantId, b);

        return new ResponseDto<>(formService.listByName(name));
    }

}
