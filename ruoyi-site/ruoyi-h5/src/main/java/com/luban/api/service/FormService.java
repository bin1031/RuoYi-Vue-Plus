package com.luban.api.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.entity.FormSubmission;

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
     * @param dto 表单数据传输对象
     * @return 是否提交成功
     */
    boolean submitFormData(H5FormSubmissionDTO dto);

    /**
     * 根据项目ID分页查询表单提交记录，支持字段过滤
     *
     * @param projectId 项目ID
     * @param fieldFilters   字段过滤条件
     * @param pageNum        页码
     * @param pageSize       每页大小
     * @return 表单提交记录分页数据
     */
    IPage<FormSubmission> pageFormSubmissionsByProjectId(Long projectId, Map<String, Object> fieldFilters, Integer pageNum, Integer pageSize);

    /**
     * 根据提交记录ID获取表单数据详情
     *
     * @param submissionId 提交记录ID
     * @return 表单数据详情
     */
    H5FormSubmissionDTO getFormDataDetail(Long submissionId);

    /**
     * 根据项目ID获取所有表单数据
     *
     * @param projectId 项目ID
     * @return 表单数据列表
     */
    List<H5FormSubmissionDTO> listFormDataByProjectId(Long projectId);

}