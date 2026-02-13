package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigModeDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigUploadDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintDTO;
import com.pcloud.booksflow.form.api.vo.FormPrintConfigVO;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfigWithBLOBs;
import com.pcloud.booksflow.form.service.FormPrintConfigService;
import com.pcloud.common.dto.ResponseDto;
import com.pcloud.common.entity.UploadResultInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
    public ResponseDto<FormPrintConfigWithBLOBs> createOrUpdate(@Validated @RequestBody FormPrintConfigDTO dto) {
        return new ResponseDto<>(formPrintConfigService.createOrUpdate(dto));
    }


    /**
     * 更新模式
     *
     * @param dto 表单打印配置DTO对象
     * @return 创建或更新后的表单打印配置对象
     */
    @ApiOperation("更新模式")
    @PostMapping("updateMode")
    public ResponseDto<Integer> updateMode(@Validated @RequestBody FormPrintConfigModeDTO dto) {
        return new ResponseDto<>(formPrintConfigService.updateMode(dto));
    }

    /**
     * 根据表单ID获取表单打印配置
     *
     * @param formId 表单ID
     * @return 表单打印配置对象
     */
    @ApiOperation("根据表单ID获取表单打印配置")
    @GetMapping("/get")
    public ResponseDto<FormPrintConfigVO> getByFormId(@RequestParam Long formId) {
        return new ResponseDto<>(formPrintConfigService.getByFormId(formId));
    }


    @ApiOperation("ai解析word")
    @GetMapping("/aiParsesWord")
    public ResponseDto<Integer> aiParsesWord(@RequestParam Long formId) {
        return new ResponseDto<>(formPrintConfigService.aiParsesWord(formId));
    }

    @ApiOperation("上传word模板")
    @PostMapping("uploadFile")
    public ResponseDto<?> updateFile(@Validated @RequestBody FormPrintConfigUploadDTO dto) {
        formPrintConfigService.createOrUpdate(dto);
        return new ResponseDto<>();
    }

    @ApiOperation("获取打印url")
    @PostMapping("print")
    public ResponseDto<UploadResultInfo> print(@Validated @RequestBody FormPrintDTO dto) throws IOException {
        return new ResponseDto<>(formPrintConfigService.print(dto));
    }


}