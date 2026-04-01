package org.dromara.md.h5.convert;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.md.h5.api.dto.H5FormSubmissionDTO;
import org.dromara.md.h5.mapper.entity.FormSubmission;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

public class FormSubmissionConvert {

    public static H5FormSubmissionDTO toDTO(FormSubmission entity) {
        if (entity == null) {
            return null;
        }

        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        BeanUtils.copyProperties(entity, dto);
        // 将JSON格式的formData转换为Map
        if (entity.getFormData() != null) {
            dto.setFormData(JSONUtil.toBean(entity.getFormData(), java.util.Map.class));
        }
        return dto;
    }

    public static List<H5FormSubmissionDTO> toDTO(List<FormSubmission> entities) {
        if (entities == null || entities.isEmpty()) {
            return new ArrayList<>();
        }
        return entities.stream().map(FormSubmissionConvert::toDTO).toList();
    }

    public static IPage<H5FormSubmissionDTO> toPageDTO(IPage<FormSubmission> page) {
        IPage<H5FormSubmissionDTO> newPage = new Page<>();
        newPage.setPages(page.getPages());
        newPage.setRecords(toDTO(page.getRecords()));
        newPage.setTotal(page.getTotal());
        newPage.setSize(page.getSize());
        newPage.setCurrent(page.getCurrent());
        return newPage;
    }

    public static FormSubmission toEntity(H5FormSubmissionDTO dto) {
        if (dto == null) {
            return null;
        }
        FormSubmission entity = new FormSubmission();
        BeanUtils.copyProperties(dto, entity);
        // 将formData Map转换为JSON字符串
        if (dto.getFormData() != null) {
            entity.setFormData(JSONUtil.toJsonStr(dto.getFormData()));
        }
        return entity;
    }
}
