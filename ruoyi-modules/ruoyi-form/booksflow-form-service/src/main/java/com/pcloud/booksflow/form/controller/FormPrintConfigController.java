package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigModeDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigUploadDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintDTO;
import com.pcloud.booksflow.form.api.vo.FormPrintConfigVO;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfig;
import com.pcloud.booksflow.form.service.FormPrintConfigService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.dromara.common.oss.entity.UploadResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

/**
 * FormPrintConfig Controller 实现增删改查接口
 *
 * @author your-name
 */
@Api(tags = "表单打印配置")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form-print-config")
public class FormPrintConfigController {

    @Autowired
    private FormPrintConfigService formPrintConfigService;

    /**
     * 创建或更新表单打印配置
     *
     * @param dto 表单打印配置DTO对象
     * @return 创建或更新后的表单打印配置对象
     */
    @ApiOperation("创建或更新表单打印配置")
    @PostMapping("/createOrUpdate")
    public FormPrintConfig createOrUpdate(@Validated @RequestBody FormPrintConfigDTO dto) {
        return formPrintConfigService.createOrUpdate(dto);
    }


    /**
     * 更新模式
     *
     * @param dto 表单打印配置DTO对象
     * @return 创建或更新后的表单打印配置对象
     */
    @ApiOperation("更新模式")
    @PostMapping("updateMode")
    public Integer updateMode(@Validated @RequestBody FormPrintConfigModeDTO dto) {
        return formPrintConfigService.updateMode(dto);
    }

    /**
     * 根据表单ID获取表单打印配置
     *
     * @param formId 表单ID
     * @return 表单打印配置对象
     */
    @ApiOperation("根据表单ID获取表单打印配置")
    @GetMapping("/get")
    public FormPrintConfigVO getByFormId(@RequestParam Long formId) {
        return formPrintConfigService.getByFormId(formId);
    }


    @ApiOperation("上传word模板")
    @PostMapping("uploadFile")
    public Long updateFile(@Validated @RequestBody FormPrintConfigUploadDTO dto) {
        return formPrintConfigService.createOrUpdate(dto);
    }

    @ApiOperation("获取打印url")
    @PostMapping("print")
    public UploadResult print(@Validated @RequestBody FormPrintDTO dto) throws IOException {
        return formPrintConfigService.print(dto);
    }


}
