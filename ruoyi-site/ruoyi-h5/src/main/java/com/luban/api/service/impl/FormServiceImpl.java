package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.FormSubmissionDao;
import com.luban.api.entity.FormSubmission;
import com.luban.api.mongo.dao.FormDataRepository;
import com.luban.api.mongo.entity.FormData;
import com.luban.api.service.FormService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private FormDataRepository formDataRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean submitFormData(Long templateFormId, String formId, Map<String, Object> formData, String ipAddress, String userAgent) {
        // 保存到MySQL
        FormSubmission formSubmission = new FormSubmission();
        formSubmission.setTemplateFormId(templateFormId);
        formSubmission.setFormId(formId);
        long currentTime = System.currentTimeMillis() / 1000;
        formSubmission.setSubmitTime(currentTime);
        formSubmission.setIpAddress(ipAddress);
        formSubmission.setUserAgent(userAgent);
        this.save(formSubmission);

        // 保存到MongoDB
        FormData formDataEntity = new FormData();
        formDataEntity.setSubmissionId(formSubmission.getId());
        formDataEntity.setTemplateFormId(templateFormId);
        formDataEntity.setFormId(formId);
        formDataEntity.setFormData(formData);
        formDataEntity.setSubmitTime(currentTime);
        formDataEntity.setIpAddress(ipAddress);
        formDataEntity.setUserAgent(userAgent);
        formDataRepository.save(formDataEntity);

        return true;
    }

    @Override
    public IPage<FormSubmission> pageFormSubmissionsByTemplateFormId(Long templateFormId, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<FormSubmission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FormSubmission::getTemplateFormId, templateFormId);
        queryWrapper.orderByDesc(FormSubmission::getSubmitTime);

        IPage<FormSubmission> page = new Page<>(pageNum, pageSize);
        return this.page(page, queryWrapper);
    }

    @Override
    public IPage<FormSubmission> pageFormSubmissionsByFormId(String formId, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<FormSubmission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FormSubmission::getFormId, formId);
        queryWrapper.orderByDesc(FormSubmission::getSubmitTime);

        IPage<FormSubmission> page = new Page<>(pageNum, pageSize);
        return this.page(page, queryWrapper);
    }

    @Override
    public FormData getFormDataDetail(Long submissionId) {
        return formDataRepository.findById(submissionId).orElse(null);
    }

    @Override
    public List<FormData> listFormDataByTemplateFormId(Long templateFormId) {
        return formDataRepository.findByTemplateFormId(templateFormId);
    }

    @Override
    public List<FormData> listFormDataByFormId(String formId) {
        return formDataRepository.findByFormId(formId);
    }
}
