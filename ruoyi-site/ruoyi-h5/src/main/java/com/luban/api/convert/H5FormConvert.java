package com.luban.api.convert;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.entity.FormSubmission;
import com.luban.api.entity.H5Form;

import java.util.List;
import java.util.Map;

public class H5FormConvert {

    public static H5FormSubmissionDTO toDTO(FormSubmission entity) {
        if (entity == null) {
            return null;
        }
        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        dto.setId(entity.getId());
        dto.setProjectId(entity.getProjectId());
        dto.setTempletFormId(entity.getTempletFormId());
        dto.setFormId(entity.getFormId());
        dto.setIpAddress(entity.getIpAddress());
        dto.setUserAgent(entity.getUserAgent());
        dto.setCreateTime(entity.getCreateTime());
        dto.setUpdateTime(entity.getUpdateTime());
        if (entity.getFormData() != null) {
            dto.setFormData(JSONUtil.toBean(entity.getFormData(), Map.class));
        }
        return dto;
    }

    public static H5FormSubmissionDTO toDTO(H5Form entity) {
        if (entity == null) {
            return null;
        }
        H5FormSubmissionDTO dto = new H5FormSubmissionDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setTempletId(entity.getTempletId());
        dto.setContentFormId(entity.getContentFormId());
        dto.setFormId(Long.valueOf(entity.getFormId()));
        dto.setCreateTime(entity.getCreateTime());
        dto.setUpdateTime(entity.getUpdateTime());
        dto.setDeleted(entity.getDeleted());
        if (entity.getAuth() != null) {
            dto.setAuth(JSONUtil.toBean(entity.getAuth(), Map.class));
        }
        if (entity.getExtendsInfo() != null) {
            dto.setExtendsInfo(JSONUtil.toBean(entity.getExtendsInfo(), Map.class));
        }
        if (entity.getFields() != null) {
            dto.setFields(JSONUtil.toBean(entity.getFields(), Map.class));
        }
        return dto;
    }

    public static List<H5FormSubmissionDTO> toDTOList(List<H5Form> entities) {
        if (entities == null || entities.isEmpty()) {
            return List.of();
        }
        return entities.stream().map(H5FormConvert::toDTO).toList();
    }
}
