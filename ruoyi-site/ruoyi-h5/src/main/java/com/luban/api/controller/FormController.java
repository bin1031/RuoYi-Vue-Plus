package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.entity.FormSubmission;
import com.luban.api.service.FormService;
import com.luban.api.util.JSON;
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

    @Autowired
    private JSON json;


    /**
     * save表单版本+1
     *
     */
    @Operation(summary = "save表单版本+1")
    @PostMapping("/saveForm")
    public Boolean saveForm(@RequestBody SubmitFormRequest request, HttpServletRequest httpRequest) {
        //TODO待完成
        return null;
    }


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

        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        dto.setProjectId(request.getProjectId());
        //TODO TODO待完成 formId
        dto.setFormId(null);
        dto.setFormData(request.getFormData());
        dto.setIpAddress(ipAddress);
        dto.setUserAgent(userAgent);
        return formService.submitFormData(dto);
    }

    /**
     * 根据项目ID分页查询表单提交记录
     *
     * @param projectId 项目ID
     * @param fieldFilters   字段过滤条件
     * @param pageNum        页码
     * @param pageSize       每页大小
     * @return 表单提交记录分页数据
     */
    @Operation(summary = "根据项目ID分页查询表单提交记录")
    @PostMapping("/page/project/{projectId}")
    public IPage<FormSubmission> pageByProjectId(
        @PathVariable Long projectId,
        @RequestBody(required = false) Map<String, Object> fieldFilters,
        @RequestParam(defaultValue = "1") Integer pageNum,
        @RequestParam(defaultValue = "10") Integer pageSize) {
        return formService.pageFormSubmissionsByProjectId(projectId, fieldFilters, pageNum, pageSize);
    }

    /**
     * 根据提交记录ID获取表单数据详情
     *
     * @param submissionId 提交记录ID
     * @return 表单数据详情
     */
    @Operation(summary = "根据提交记录ID获取表单数据详情")
    @GetMapping("/detail/{submissionId}")
    public H5FormSubmissionDTO getFormDataDetail(@PathVariable Long submissionId) {
        return formService.getFormDataDetail(submissionId);
    }

    /**
     * 根据项目ID获取所有表单数据
     *
     * @param projectId 项目ID
     * @return 表单数据列表
     */
    @Operation(summary = "根据项目ID获取所有表单数据")
    @GetMapping("/list/project/{projectId}")
    public List<H5FormSubmissionDTO> listByProjectId(@PathVariable Long projectId) {
        return formService.listFormDataByProjectId(projectId);
    }

    /**
     * 获取客户端IP地址
     *
     * @param request HttpServletRequest对象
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

    @Getter
    @Setter
    public static class SubmitFormRequest {
        private Long projectId;
        private Map<String, Object> formData;
    }
}
