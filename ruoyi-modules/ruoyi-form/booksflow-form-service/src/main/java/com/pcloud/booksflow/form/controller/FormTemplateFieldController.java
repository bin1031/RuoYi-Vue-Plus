package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.mybatis.entity.FormTemplateField;
import com.pcloud.booksflow.form.service.FormTemplateFieldService;

import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * FormTemplateField Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@Api(tags = "表单模板字段")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/template-field")
public class FormTemplateFieldController {

    @Autowired
    private FormTemplateFieldService formTemplateFieldService;

    /**
     * 创建新的表单模板字段
     *
     * @param formTemplateField 表单模板字段对象
     * @return 创建后的表单模板字段对象
     */
    @PostMapping("/create")
    public FormTemplateField create(@RequestBody FormTemplateField formTemplateField) {
        return formTemplateFieldService.create(formTemplateField);
    }

    /**
     * 根据ID获取表单模板字段
     *
     * @param id 表单模板字段ID
     * @return 表单模板字段对象
     */
    @GetMapping("/get")
    public FormTemplateField getById(@RequestParam Long id) {
        return formTemplateFieldService.getById(id);
    }

    /**
     * 更新表单模板字段信息
     *
     * @param id                表单模板字段ID
     * @param formTemplateField 更新的表单模板字段对象
     * @return 更新后的表单模板字段对象
     */
    @PostMapping("/update")
    public Integer update(@RequestParam Long id, @RequestBody FormTemplateField formTemplateField) {
        return formTemplateFieldService.update(id, formTemplateField);
    }

    /**
     * 删除表单模板字段
     *
     * @param id 表单模板字段ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    public Integer delete(@RequestParam Long id) {
        return formTemplateFieldService.delete(id);
    }
}
