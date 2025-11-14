package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.entity.FormSubmission;
import com.luban.api.mongo.entity.FormData;
import com.luban.api.service.FormService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 表单控制器
 * </p>
 *
 * @author your-name
 */
@RestController
@RequestMapping("/form")
@Tag(name = "表单管理", description = "表单提交与查询")
@Slf4j
public class FormController {

    @Autowired
    private FormService formService;

    /**
     * 提交表单数据
     *
     * @param request 请求体包含表单数据
     * @return 是否提交成功
     */
    @Operation(summary = "提交表单数据")
    @PostMapping("/submit")
    public Boolean submitForm(@RequestBody SubmitFormRequest request, HttpServletRequest httpRequest) {
        // 获取客户端IP地址
        String ipAddress = getClientIpAddress(httpRequest);
        // 获取User-Agent
        String userAgent = httpRequest.getHeader("User-Agent");

        return formService.submitFormData(
                request.getTemplateFormId(),
                request.getFormId(),
                request.getFormData(),
                ipAddress,
                userAgent
        );
    }

    /**
     * 根据模板表单ID分页查询表单提交记录
     *
     * @param templateFormId 模板表单ID
     * @param pageNum        页码
     * @param pageSize       每页大小
     * @return 表单提交记录分页数据
     */
    @Operation(summary = "根据模板表单ID分页查询表单提交记录")
    @GetMapping("/page/template/{templateFormId}")
    public IPage<FormSubmission> pageByTemplateFormId(
            @PathVariable Long templateFormId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return formService.pageFormSubmissionsByTemplateFormId(templateFormId, pageNum, pageSize);
    }

    /**
     * 根据表单ID分页查询表单提交记录
     *
     * @param formId   表单ID
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 表单提交记录分页数据
     */
    @Operation(summary = "根据表单ID分页查询表单提交记录")
    @GetMapping("/page/form/{formId}")
    public IPage<FormSubmission> pageByFormId(
            @PathVariable String formId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return formService.pageFormSubmissionsByFormId(formId, pageNum, pageSize);
    }

    /**
     * 根据提交记录ID获取表单数据详情
     *
     * @param submissionId 提交记录ID
     * @return 表单数据详情
     */
    @Operation(summary = "根据提交记录ID获取表单数据详情")
    @GetMapping("/detail/{submissionId}")
    public FormData getFormDataDetail(@PathVariable Long submissionId) {
        return formService.getFormDataDetail(submissionId);
    }

    /**
     * 根据模板表单ID获取所有表单数据
     *
     * @param templateFormId 模板表单ID
     * @return 表单数据列表
     */
    @Operation(summary = "根据模板表单ID获取所有表单数据")
    @GetMapping("/list/template/{templateFormId}")
    public List<FormData> listByTemplateFormId(@PathVariable Long templateFormId) {
        return formService.listFormDataByTemplateFormId(templateFormId);
    }

    /**
     * 根据表单ID获取所有表单数据
     *
     * @param formId 表单ID
     * @return 表单数据列表
     */
    @Operation(summary = "根据表单ID获取所有表单数据")
    @GetMapping("/list/form/{formId}")
    public List<FormData> listByFormId(@PathVariable String formId) {
        return formService.listFormDataByFormId(formId);
    }

    /**
     * 获取客户端IP地址
     *
     * @param request HTTP请求
     * @return 客户端IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        String ipAddress = request.getHeader("X-Forwarded-For");
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getHeader("Proxy-Client-IP");
        }
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getRemoteAddr();
        }
        return ipAddress;
    }

    /**
     * 提交表单请求类
     */
    @Setter
    @Getter
    public static class SubmitFormRequest {
        /**
         * 模板表单ID
         */
        private Long templateFormId;

        /**
         * 表单ID
         */
        private String formId;

        /**
         * 表单数据 ，key为字段id，value为字段值
         */
        private Map<String, Object> formData;

    }
}
