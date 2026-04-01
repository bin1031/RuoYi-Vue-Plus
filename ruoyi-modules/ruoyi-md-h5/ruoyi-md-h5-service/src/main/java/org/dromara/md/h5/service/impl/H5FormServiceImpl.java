package org.dromara.md.h5.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.md.form.service.FormService;
import org.dromara.md.h5.convert.FormSubmissionConvert;
import org.dromara.md.h5.convert.H5FormConvert;
import org.dromara.md.h5.mapper.mapper.FormSubmissionDao;
import org.dromara.md.h5.api.dto.H5FormSubmissionDTO;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.mapper.entity.FormSubmission;
import org.dromara.md.h5.mapper.entity.H5Form;
import org.dromara.md.h5.service.H5FormDefinitionService;
import org.dromara.md.h5.service.H5FormService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class H5FormServiceImpl extends ServiceImpl<FormSubmissionDao, FormSubmission> implements H5FormService {

    private final FormSubmissionDao formSubmissionDao;
    private final FormService formService;
    private final H5FormDefinitionService h5FormDefinitionService;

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
        List<H5ProjectContentDTO.FormElement> formElements = extractFormElements(content);
        saveFormElements(formElements);
        return formElements.size();
    }

    private List<H5ProjectContentDTO.FormElement> extractFormElements(H5ProjectContentDTO content) {
        List<H5ProjectContentDTO.FormElement> formElements = new ArrayList<>();
        if (content == null || content.getLayouts() == null) {
            return formElements;
        }
        for (H5ProjectContentDTO.Layout layout : content.getLayouts()) {
            if (layout.getElements() != null) {
                extractFormElementsFromList(layout.getElements(), formElements);
            }
        }
        return formElements;
    }

    private void extractFormElementsFromList(List<H5ProjectContentDTO.Element> elements,
                                           List<H5ProjectContentDTO.FormElement> formElements) {
        if (elements == null || elements.isEmpty()) {
            return;
        }
        for (H5ProjectContentDTO.Element element : elements) {
            if (element == null) {
                continue;
            }
            if (H5ProjectContentDTO.ElementType.FORM.equals(element.getType())) {
                formElements.add((H5ProjectContentDTO.FormElement) element);
            }
            if (element instanceof H5ProjectContentDTO.GroupElement) {
                H5ProjectContentDTO.GroupElement groupElement = (H5ProjectContentDTO.GroupElement) element;
                if (groupElement.getElements() != null) {
                    extractFormElementsFromList(groupElement.getElements(), formElements);
                }
            }
        }
    }

    private void saveFormElements(List<H5ProjectContentDTO.FormElement> formElements) {
        if (formElements == null || formElements.isEmpty()) {
            return;
        }
        for (H5ProjectContentDTO.FormElement formElement : formElements) {
            saveSingleFormElement(formElement);
        }
    }

    private void saveSingleFormElement(H5ProjectContentDTO.FormElement formElement) {
        if (formElement == null) {
            return;
        }
        log.info("发现表单组件: UUID={}, Title={}, FormSchema={}, FormData={}",
            formElement.getUuid(),
            formElement.getTitle(),
            formElement.getFormSchema(),
            formElement.getFormData());
    }

    @Override
    public List<H5FormSubmissionDTO> getEditorForms(Long templateId, Boolean hasDeleted) {
        List<H5Form> h5Forms = h5FormDefinitionService.listByTempletId(templateId, hasDeleted);
        return H5FormConvert.toDTOList(h5Forms);
    }

    @Override
    public List<H5FormSubmissionDTO> getEditorTemplateForms(Long templateFormId) {
        H5Form h5Form = h5FormDefinitionService.getByTempletFormId(templateFormId);
        if (h5Form == null) {
            return new ArrayList<>();
        }
        return List.of(H5FormConvert.toDTO(h5Form));
    }
}
