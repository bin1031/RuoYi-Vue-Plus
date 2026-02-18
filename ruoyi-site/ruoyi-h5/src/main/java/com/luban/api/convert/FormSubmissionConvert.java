package com.luban.api.convert;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.luban.api.dto.H5FormSubmissionDTO;
import com.luban.api.entity.FormSubmission;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 表单提交转换器
 *
 * @author your-name
 */
public class FormSubmissionConvert {

    /**
     * 将FormSubmission实体转换为H5FormSubmissionDTO
     *
     * @param entity FormSubmission实体
     * @return H5FormSubmissionDTO
     */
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
        // 将IP地址转换为字符串
        dto.setIpAddress(entity.getIpAddress());
        return dto;
    }

    /**
     * 将FormSubmission实体列表转换为H5FormSubmissionDTO列表
     *
     * @param entities FormSubmission实体列表
     * @return H5FormSubmissionDTO列表
     */
    public static List<H5FormSubmissionDTO> toDTO(List<FormSubmission> entities) {
        List<H5FormSubmissionDTO> dtoList = new ArrayList<>();
        if (entities == null) {
            return dtoList;
        }

        for (FormSubmission entity : entities) {
            dtoList.add(toDTO(entity));
        }
        return dtoList;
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

    /**
     * 将H5FormSubmissionDTO转换为FormSubmission实体
     *
     * @param dto H5FormSubmissionDTO
     * @return FormSubmission实体
     */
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
