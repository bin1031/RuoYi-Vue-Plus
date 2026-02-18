package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.service.H5FormService;
import com.luban.api.util.JSON;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.ServletUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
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
public class H5FormController {

    @Autowired
    private H5FormService formService;

    @Autowired
    private JSON json;


    /**
     * save表单版本+1
     */
    @Operation(summary = "save表单版本+1")
    @PostMapping("/saveForm")
    public Boolean saveForm(@RequestBody SubmitFormRequest request, HttpServletRequest httpRequest) {
        // 获取客户端IP地址
        String ipAddress = ServletUtils.getClientIP();
        // 获取User-Agent
        String userAgent = httpRequest.getHeader("User-Agent");

        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        // 从请求中获取formId和templetFormId
        dto.setFormId(request.getFormId());
        dto.setTempletFormId(request.getTemplateFormId());

        // 如果formData为空，初始化为Map
        Map<String, Object> formData = request.getFormData();
        if (formData == null) {
            formData = new HashMap<>();
        }

        // 添加版本信息到formData
        // 版本号可以基于当前时间戳或自增计数器
        long version = System.currentTimeMillis() / 1000; // 使用时间戳作为版本号
        formData.put("version", version);
        formData.put("saveTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        dto.setFormData(formData);
        dto.setIpAddress(ipAddress);
        dto.setUserAgent(userAgent);

        return formService.submitFormData(dto);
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
        String ipAddress = ServletUtils.getClientIP();
        // 获取User-Agent
        String userAgent = httpRequest.getHeader("User-Agent");

        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        dto.setFormId(request.getFormId());
        dto.setTempletFormId(request.getTemplateFormId());
        dto.setFormData(request.getFormData());
        dto.setIpAddress(ipAddress);
        dto.setUserAgent(userAgent);
        var 提交参数例子 = """
            {
                "templet_form_id": 450055,
                "form_id": "461709",
                "form_data": {
                  "19fef684-b6ef-4bfb-8d68-603c99444ac5": "文本内容",
                  "6cbf9138-a20d-428c-b635-291246da3926": "13255556645",
                  "14154ccc-c2b3-4d27-8eb2-e3e422af294f": "1713322582323@qq.com"
                }
              }

            """;
        return formService.submitFormData(dto);
    }

    /**
     * 根据templateFormId获取所有表单数据
     *
     * @param templateFormId templateFormId
     * @return 表单数据列表
     */
    @Operation(summary = "分页查询提交数据")
    @GetMapping("/list/detail/page")
    public IPage<H5FormSubmissionDTO> listDetailPage(@RequestParam Long templateFormId,
                                                     @RequestParam String orderBy,
                                                     @RequestParam(defaultValue = "1") Integer pageNum,
                                                     @RequestParam(defaultValue = "10") Integer pageSize) {

        String getEditorTemplateFormResp返回结构 = """
        {
            "page": "1",
            "page_size": "20",
            "total": 2,
            "data": [
                {
                    "id": 26964584,
                    "form_id": 461709,
                    "data": "{\\"19fef684-b6ef-4bfb-8d68-603c99444ac5\\":\\"1\\",\\"14154ccc-c2b3-4d27-8eb2-e3e422af294f\\":\\"1212@134.com\\",\\"b8256478-4f71-4484-a859-f71628c6107a\\":\\"5656456456\\"}",
                    "ip": "27.17.43.218, 110.75.191.49",
                    "deleted_at": null,
                    "created_at": "2025-11-14 17:25:52",
                    "updated_at": "2025-11-14 17:25:52",
                    "platform_user_id": 0
                },
                {
                    "id": 26963271,
                    "form_id": 461709,
                    "data": "{\\"19fef684-b6ef-4bfb-8d68-603c99444ac5\\":\\"文本内容\\",\\"6cbf9138-a20d-428c-b635-291246da3926\\":\\"13255556645\\",\\"14154ccc-c2b3-4d27-8eb2-e3e422af294f\\":\\"1713322582323@qq.com\\"}",
                    "ip": "27.17.43.218, 110.75.191.24",
                    "deleted_at": null,
                    "created_at": "2025-11-14 14:17:44",
                    "updated_at": "2025-11-14 14:17:44",
                    "platform_user_id": 0
                }
            ]
        }
            """;
        return formService.listDetailPage(templateFormId,
            orderBy,
            pageNum,
            pageSize);
    }

    @Operation(summary = "获取所有表单")
    @GetMapping("editor/forms")
    public List<H5FormSubmissionDTO> editorForms(@RequestParam Long templateId,
                                                 @RequestParam(required = false, defaultValue = "true") Boolean hasDeleted) {
        return formService.getEditorForms(templateId, hasDeleted);
    }

    String getEditorForms返回结构 = """
        {
            "current_page": 1,
            "data": [
                {
                    "id": 450055,
                    "name": "表单1",
                    "templet_id": 7512497,
                    "content_form_id": "c8a6b97e-f5ab-48c8-8e29-ce1b139c3488",
                    "form_id": "461709",
                    "deleted_at": null,
                    "created_at": "2025-11-14 14:17:10",
                    "updated_at": "2025-11-14 14:17:10"
                }
            ],
            "first_page_url": "\\/?page=1",
            "from": 1,
            "next_page_url": null,
            "path": "\\/",
            "per_page": 1000,
            "prev_page_url": null,
            "to": 1
        }

        """;


    @Operation(summary = "获取所有表单相关字段")
    @GetMapping("editor/templateForms")
    public List<H5FormSubmissionDTO> editorTemplateForms(@RequestParam Long templateFormId) {
        return formService.getEditorTemplateForms(templateFormId);
    }

    String editorTemplateForms返回结构 = """
        {
            "id": 450055,
            "name": "表单1",
            "templet_id": 7512497,
            "content_form_id": "c8a6b97e-f5ab-48c8-8e29-ce1b139c3488",
            "form_id": "461709",
            "deleted_at": null,
            "created_at": "2025-11-14 14:17:10",
            "updated_at": "2025-11-14 17:25:18",
            "auth": {
                "wechat": 0,
                "max_count": "",
                "wechat_limit": {
                    "type": "wechat",
                    "count": "",
                    "value": false,
                    "label": "微信限制",
                    "limit": "max"
                },
                "ip_limit": {
                    "type": "ip",
                    "count": "",
                    "value": false,
                    "label": "IP限制",
                    "limit": "max"
                },
                "equipment_limit": {
                    "type": "equipment",
                    "count": "",
                    "value": false,
                    "label": "设备限制",
                    "limit": "max"
                }
            },
            "extends": {
                "questions": []
            },
            "fields": {
                "19fef684-b6ef-4bfb-8d68-603c99444ac5": "您的姓名修改",
                "14154ccc-c2b3-4d27-8eb2-e3e422af294f": "您的电子邮箱地址",
                "b8256478-4f71-4484-a859-f71628c6107a": "测试新加文本"
            }
        }
        """;


    @Getter
    @Setter
    public static class SubmitFormRequest {
        private Long templateFormId;
        private Long formId;
        private Map<String, Object> formData;
    }
}
