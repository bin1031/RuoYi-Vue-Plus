package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormTemplateDTO;
import com.pcloud.booksflow.form.api.vo.FormTemplateVO;
import com.pcloud.booksflow.form.service.FormTemplateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.dromara.common.core.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * FormTemplate Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@Api(tags = "表单模板")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/template")
public class FormTemplateController {

    @Autowired
    private FormTemplateService formTemplateService;

    /**
     * 更新表单模板信息，新增记录，版本 + 1
     *
     * @param dto 更新的表单模板对象
     * @return 更新后的表单模板对象
     */
    @PostMapping("/saveByVersion")
    public Long saveByVersion(@Validated @RequestBody FormTemplateDTO dto) {
        return formTemplateService.saveUpVersion(dto).getId();
    }

    /**
     * 根据ID获取表单模板
     *
     * @param id 表单模板ID
     * @return 表单模板对象
     */
    @GetMapping("/get")
    public FormTemplateVO getById(@RequestParam Long id,
                                  @RequestParam(required = false) Boolean show,
                                  @RequestParam(required = false) Boolean tree) {
        return formTemplateService.getVOById(id, show, tree);
    }

    /**
     * 查询相同formId下的最新的form模板
     *
     * @return 表单模板列表
     */
    @ApiOperation(value = "获取最新版本表单模板", notes = "根据formId或formCode 获取最新版本的表单模板")
    @GetMapping("/get/maxVersion")
    public FormTemplateVO getMaxVersion(@ApiParam(value = "表单编码，参数二选一")
                                        @RequestParam(required = false) String formCode,
                                        @ApiParam(value = "表单id，参数二选一")
                                        @RequestParam(required = false) Long formId,
                                        @ApiParam(value = "是否显示")
                                        @RequestParam(required = false) Boolean show,
                                        @ApiParam(value = "tree")
                                        @RequestParam(required = false) Boolean tree) {
        if (formId == null && formCode == null) {
            throw new ServiceException("formId or formCode is required");
        }
        if (formCode != null) {
            return formTemplateService.getVOMaxVersion(formCode, show, tree);
        } else {
            return formTemplateService.getVOMaxVersion(formId, show, tree);
        }
    }

}
