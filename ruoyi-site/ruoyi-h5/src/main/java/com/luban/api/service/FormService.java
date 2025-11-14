package com.luban.api.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.luban.api.entity.FormSubmission;
import com.luban.api.mongo.entity.FormData;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 表单服务类
 * </p>
 *
 * @author lizhw
 */
public interface FormService extends IService<FormSubmission> {

    /**
     * 提交表单数据
     *
     * @param templateFormId 模板表单ID
     * @param formId         表单ID
     * @param formData       表单数据
     * @param ipAddress      IP地址
     * @param userAgent      用户代理
     * @return 是否提交成功
     */
    boolean submitFormData(Long templateFormId, String formId, Map<String, Object> formData, String ipAddress, String userAgent);

    /**
     * 根据模板表单ID分页查询表单提交记录
     *
     * @param templateFormId 模板表单ID
     * @param pageNum        页码
     * @param pageSize       每页大小
     * @return 表单提交记录分页数据
     */
    IPage<FormSubmission> pageFormSubmissionsByTemplateFormId(Long templateFormId, Integer pageNum, Integer pageSize);

    /**
     * 根据表单ID分页查询表单提交记录
     *
     * @param formId   表单ID
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 表单提交记录分页数据
     */
    IPage<FormSubmission> pageFormSubmissionsByFormId(String formId, Integer pageNum, Integer pageSize);

    /**
     * 根据提交记录ID获取表单数据详情
     *
     * @param submissionId 提交记录ID
     * @return 表单数据详情
     */
    FormData getFormDataDetail(Long submissionId);

    /**
     * 根据模板表单ID获取所有表单数据
     *
     * @param templateFormId 模板表单ID
     * @return 表单数据列表
     */
    List<FormData> listFormDataByTemplateFormId(Long templateFormId);

    /**
     * 根据表单ID获取所有表单数据
     *
     * @param formId 表单ID
     * @return 表单数据列表
     */
    List<FormData> listFormDataByFormId(String formId);
}
