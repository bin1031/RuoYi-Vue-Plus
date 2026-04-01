package org.dromara.md.h5.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.md.h5.api.dto.H5FormSubmissionDTO;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.mapper.entity.FormSubmission;

import java.util.List;

/**
 * <p>
 * 表单服务类
 * </p>
 *
 * @author lizhw
 */
public interface H5FormService extends IService<FormSubmission> {

    /**
     * 提交表单数据
     *
     * @param dto 表单数据传输对象
     * @return 是否提交成功
     */
    boolean submitFormData(H5FormSubmissionDTO dto);

    /**
     * 获取所有表单信息
     *
     * @param templateId 模板ID
     * @param hasDeleted 是否包含已删除的表单
     * @return 表单信息列表
     */
    List<H5FormSubmissionDTO> getEditorForms(Long templateId, Boolean hasDeleted);

    /**
     * 获取所有表单相关字段
     *
     * @param templateFormId 模板表单ID
     * @return 表单相关字段列表
     */
    List<H5FormSubmissionDTO> getEditorTemplateForms(Long templateFormId);

    /**
     * 分页查询提交数据
     *
     * @param templateFormId 模板表单ID
     * @param orderBy 排序字段
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 提交数据列表
     */
    IPage<H5FormSubmissionDTO> listDetailPage(Long templateFormId, String orderBy, Integer pageNum, Integer pageSize);

    long saveForm(H5ProjectContentDTO content);
}
