package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dromara.md.form.service.FormService;
import com.luban.api.convert.FormSubmissionConvert;
import com.luban.api.dao.FormSubmissionDao;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.dto.H5ProjectContentDTO;
import com.luban.api.entity.FormSubmission;
import com.luban.api.service.H5FormService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 表单服务实现类
 * </p>
 *
 * @author lizhw
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class H5FormServiceImpl extends ServiceImpl<FormSubmissionDao, FormSubmission> implements H5FormService {

    private final FormSubmissionDao formSubmissionDao;
    private final FormService formService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean submitFormData(H5FormSubmissionDTO dto) {
        FormSubmission entity = FormSubmissionConvert.toEntity(dto);
        entity.setId(null);
        return this.save(entity);
    }


    @Override
    public IPage<H5FormSubmissionDTO> listDetailPage(Long templateFormId, String orderBy, Integer pageNum, Integer pageSize) {
        Page<FormSubmission> page = this.lambdaQuery()
            .eq(FormSubmission::getTempletFormId, templateFormId)
            .orderByDesc(FormSubmission::getCreateTime)
            .page(new Page<>(pageNum, pageSize));
        return FormSubmissionConvert.toPageDTO(page);
    }

    @Override
    public long saveForm(H5ProjectContentDTO content) {
        // 步骤1: 获取所有form组件
        List<H5ProjectContentDTO.FormElement> formElements = extractFormElements(content);

        // 步骤2: 保存所有form组件
        saveFormElements(formElements);

        return formElements.size();
    }

    /**
     * 步骤1: 从H5项目内容中提取所有表单组件
     *
     * @param content H5项目内容
     * @return 表单组件列表
     */
    private List<H5ProjectContentDTO.FormElement> extractFormElements(H5ProjectContentDTO content) {
        List<H5ProjectContentDTO.FormElement> formElements = new ArrayList<>();

        if (content == null || content.getLayouts() == null) {
            return formElements;
        }

        // 遍历所有布局，提取表单元素
        for (H5ProjectContentDTO.Layout layout : content.getLayouts()) {
            if (layout.getElements() != null) {
                extractFormElementsFromList(layout.getElements(), formElements);
            }
        }

        return formElements;
    }

    /**
     * 从元素列表中递归提取表单组件
     *
     * @param elements 元素列表
     * @param formElements 收集到的表单组件列表
     */
    private void extractFormElementsFromList(List<H5ProjectContentDTO.Element> elements,
                                           List<H5ProjectContentDTO.FormElement> formElements) {
        if (elements == null || elements.isEmpty()) {
            return;
        }

        for (H5ProjectContentDTO.Element element : elements) {
            if (element == null) {
                continue;
            }

            // 如果是表单元素，添加到结果列表
            if (H5ProjectContentDTO.ElementType.FORM.equals(element.getType())) {
                formElements.add((H5ProjectContentDTO.FormElement) element);
            }

            // 递归处理组元素中的子元素
            if (element instanceof H5ProjectContentDTO.GroupElement) {
                H5ProjectContentDTO.GroupElement groupElement = (H5ProjectContentDTO.GroupElement) element;
                if (groupElement.getElements() != null) {
                    extractFormElementsFromList(groupElement.getElements(), formElements);
                }
            }
        }
    }

    /**
     * 步骤2: 保存表单组件列表
     *
     * @param formElements 表单组件列表
     */
    private void saveFormElements(List<H5ProjectContentDTO.FormElement> formElements) {
        if (formElements == null || formElements.isEmpty()) {
            return;
        }

        for (H5ProjectContentDTO.FormElement formElement : formElements) {
            saveSingleFormElement(formElement);
        }
    }

    /**
     * 保存单个表单组件
     *
     * @param formElement 表单组件
     */
    private void saveSingleFormElement(H5ProjectContentDTO.FormElement formElement) {
        if (formElement == null) {
            return;
        }

        // 记录表单组件信息到日志
        log.info("发现表单组件: UUID={}, Title={}, FormSchema={}, FormData={}",
            formElement.getUuid(),
            formElement.getTitle(),
            formElement.getFormSchema(),
            formElement.getFormData());

//        formService.create()

        // TODO: 这里可以根据实际需求决定是否需要保存到数据库
        // 如果需要保存到数据库，可以创建相应的实体类和服务
    }


    @Override
    public List<H5FormSubmissionDTO> getEditorForms(Long templateId, Boolean hasDeleted) {
        // 由于当前模块没有表单定义表，返回空列表作为占位符
        // 实际实现应查询 ruoyi-form 模块中的表单数据
        return new ArrayList<>();
    }

    @Override
    public List<H5FormSubmissionDTO> getEditorTemplateForms(Long templateFormId) {
        // 由于当前模块没有表单定义表，返回空列表作为占位符
        // 实际实现应查询 ruoyi-form 模块中的表单数据
        return new ArrayList<>();
    }


}
