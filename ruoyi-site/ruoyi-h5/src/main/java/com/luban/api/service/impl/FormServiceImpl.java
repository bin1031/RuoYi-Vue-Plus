package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.convert.FormSubmissionConvert;
import com.luban.api.dao.FormSubmissionDao;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.entity.FormSubmission;
import com.luban.api.service.FormService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 表单服务实现类
 * </p>
 *
 * @author lizhw
 */
@Service
public class FormServiceImpl extends ServiceImpl<FormSubmissionDao, FormSubmission> implements FormService {

    private final FormSubmissionDao formSubmissionDao;

    public FormServiceImpl(FormSubmissionDao formSubmissionDao) {
        this.formSubmissionDao = formSubmissionDao;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean submitFormData(H5FormSubmissionDTO dto) {
        // 转换DTO为实体并保存到MySQL
        FormSubmission entity = FormSubmissionConvert.toEntity(dto);
        // 设置创建和更新时间
        long currentTime = System.currentTimeMillis();
        entity.setId(null);
        entity.setCreateTime(currentTime);
        entity.setUpdateTime(currentTime);
        return this.save(entity);
    }

    @Override
    public IPage<FormSubmission> pageFormSubmissionsByProjectId(Long projectId, Map<String, Object> fieldFilters, Integer pageNum, Integer pageSize) {
        IPage<FormSubmission> page = new Page<>(pageNum, pageSize);
        return formSubmissionDao.selectByProjectIdWithFieldFilters(page, projectId, fieldFilters);
    }

    @Override
    public H5FormSubmissionDTO getFormDataDetail(Long submissionId) {
        FormSubmission formSubmission = this.getById(submissionId);
        return FormSubmissionConvert.toDTO(formSubmission);
    }

    @Override
    public List<H5FormSubmissionDTO> listFormDataByProjectId(Long projectId) {
        List<FormSubmission> formSubmissions = this.lambdaQuery()
            .eq(FormSubmission::getProjectId, projectId)
            .list();
        return FormSubmissionConvert.toDTO(formSubmissions);
    }

}
