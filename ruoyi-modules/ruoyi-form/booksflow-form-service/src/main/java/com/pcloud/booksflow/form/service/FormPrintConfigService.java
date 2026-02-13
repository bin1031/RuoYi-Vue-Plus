package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigModeDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigUploadDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintDTO;
import com.pcloud.booksflow.form.api.vo.FormPrintConfigVO;
import com.pcloud.booksflow.form.mybatis.entity.Form;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfig;
import com.pcloud.booksflow.form.mybatis.mapper.FormPrintConfigMapper;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.booksflow.form.utils.poi.WordTemplateProcessor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.oss.core.OssClient;
import org.dromara.common.oss.entity.UploadResult;
import org.dromara.common.oss.factory.OssFactory;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * FormPrintConfig Service 实现增删改查业务逻辑
 */
@Slf4j
@Service
public class FormPrintConfigService extends ServiceImpl<FormPrintConfigMapper, FormPrintConfig> {

    @Autowired
    private FormService formService;

    /**
     * 创建或更新表单打印配置
     *
     * @param dto 表单打印配置对象
     * @return 创建或更新后的表单打印配置对象
     */
    public FormPrintConfig createOrUpdate(FormPrintConfigDTO dto) {
        // 创建操作
        FormPrintConfig entity = getEntityByFormId(dto.getFormId());
        if (entity != null) {
            // 更新操作
            BeanUtil.copyProperties(dto, entity, "printFields");
            entity.setUpdatedBy(UserUtils.getUserId());
            entity.setUpdateTime(new Date());
            entity.setId(entity.getId());
            baseMapper.updateById(entity);
        } else {
            entity = new FormPrintConfig();
            BeanUtil.copyProperties(dto, entity, "printFields");
            entity.setCreatedBy(UserUtils.getUserId());
            entity.setCreateTime(new Date());
            baseMapper.insert(entity);
        }
        return entity;
    }

    /**
     * 根据表单ID获取表单打印配置
     *
     * @param formId 表单ID
     * @return 表单打印配置对象
     */
    public FormPrintConfigVO getByFormId(Long formId) {
        LambdaQueryWrapper<FormPrintConfig> queryWrapper = new LambdaQueryWrapper<FormPrintConfig>()
            .eq(FormPrintConfig::getFormId, formId)
            .orderByDesc(FormPrintConfig::getId);
        List<FormPrintConfig> formPrintConfigs = baseMapper.selectList(queryWrapper);
        if (!formPrintConfigs.isEmpty()) {
            return BeanUtil.copyProperties(formPrintConfigs.get(0), FormPrintConfigVO.class);
        } else {
            return null;
        }
    }

    public FormPrintConfig getEntityByFormId(Long formId) {
        LambdaQueryWrapper<FormPrintConfig> queryWrapper = new LambdaQueryWrapper<FormPrintConfig>()
            .eq(FormPrintConfig::getFormId, formId)
            .orderByDesc(FormPrintConfig::getId);
        List<FormPrintConfig> formPrintConfigs = baseMapper.selectList(queryWrapper);
        if (!formPrintConfigs.isEmpty()) {
            return formPrintConfigs.get(0);
        } else {
            return null;
        }
    }

    /**
     * 根据表单code获取表单打印配置
     *
     * @param formCode 表单code
     * @return 表单打印配置对象
     */
    public FormPrintConfigVO getByFormCode(String formCode) {
        Form form = formService.getByCode(formCode);
        if (form == null) {
            return null;
        }
        return getByFormId(form.getId());
    }

    public FormPrintConfig getEntityByFormCode(String formCode) {
        Form form = formService.getByCode(formCode);
        if (form == null) {
            return null;
        }
        return getEntityByFormId(form.getId());
    }

    public int updateMode(FormPrintConfigModeDTO dto) {
        FormPrintConfig entity = new FormPrintConfig();
        FormPrintConfig config = getEntityByFormId(dto.getFormId());
        if (config != null) {
            entity.setId(config.getId());
            entity.setMode(dto.getMode());
            return baseMapper.updateById(entity);
        } else {
            entity.setMode(dto.getMode());
            entity.setCreatedBy(UserUtils.getUserId());
            entity.setCreateTime(new Date());
            return baseMapper.insert(entity);
        }
    }

    public Long createOrUpdate(FormPrintConfigUploadDTO dto) {
        // 创建操作
        Long userId = UserUtils.getUserId();
        FormPrintConfig upEntity = new FormPrintConfig();
        FormPrintConfig _config = getEntityByFormId(dto.getFormId());
        if (_config != null) {
            // 更新操作
            BeanUtil.copyProperties(dto, upEntity);
            upEntity.setId(_config.getId());
            upEntity.setUpdatedBy(userId);
            upEntity.setUpdateTime(new Date());
            baseMapper.updateById(upEntity);
        } else {
            BeanUtil.copyProperties(dto, upEntity);
            upEntity.setCreatedBy(userId);
            upEntity.setCreateTime(new Date());
            baseMapper.insert(upEntity);
        }
        return upEntity.getId();
    }

    public UploadResult print(FormPrintDTO dto) throws IOException {
        FormPrintConfig config = null;
        if (StringUtils.isNotBlank(dto.getFormCode())) {
            config = getEntityByFormCode(dto.getFormCode());
        } else if (dto.getFormId() != null) {
            config = getEntityByFormId(dto.getFormId());
        }
        if (config == null) {
            throw new ServiceException("未找到打印配置");
        }
        String fileName = config.getFileName();
        String fileType = config.getFileType();
        if (StringUtils.isBlank(fileName)) {
            throw new ServiceException("未找到文件名");
        }
        if (StringUtils.isBlank(fileType)) {
            throw new ServiceException("未找到文件类型");
        }
        if (!fileType.trim().equalsIgnoreCase("docx")) {
            throw new ServiceException("只支持docx文件");
        }
        OssClient storage = OssFactory.instance();
//        storage.download(config.getFileUrl())
//
//        try (WordTemplateProcessor processor = new WordTemplateProcessor(new ByteArrayInputStream(bytes))) {
//            processor.push(dto.getData());
//            XWPFDocument docx = processor.getDocx();
//            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
//                docx.write(baos);
//                return storage.upload(file, suffix);
//            }
//        }
        return null;
    }
}
