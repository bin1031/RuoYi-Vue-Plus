package com.pcloud.booksflow.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import com.commons.weboffice.api.model.wps.CreateFileRequest;
import com.commons.weboffice.api.model.wps.CreateFileResponse;
import com.commons.weboffice.api.model.wps.UserPermission;
import com.commons.weboffice.api.service.wps.WpsWebOfficeService;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigModeDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintConfigUploadDTO;
import com.pcloud.booksflow.form.api.dto.FormPrintDTO;
import com.pcloud.booksflow.form.api.vo.FormPrintConfigVO;
import com.pcloud.booksflow.form.mybatis.entity.Form;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfig;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfigExample;
import com.pcloud.booksflow.form.mybatis.entity.FormPrintConfigWithBLOBs;
import com.pcloud.booksflow.form.mybatis.mapper.FormPrintConfigMapperExt;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.booksflow.form.utils.poi.WordTemplateProcessor;
import com.pcloud.common.entity.UploadResultInfo;
import com.pcloud.common.exceptions.BizException;
import com.pcloud.common.utils.FileUtils;
import com.pcloud.common.utils.aliyun.OssUtils;
import com.pcloud.common.utils.string.StringUtil;
import com.pcloud.llm.cockpit.api.domain.dto.request.WorkflowRequestBody;
import com.pcloud.llm.cockpit.api.domain.dto.response.CompletionResponse;
import com.pcloud.llm.cockpit.client.DifyClient;
import com.pcloud.universe.commons.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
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
public class FormPrintConfigService {

    @Autowired
    private FormPrintConfigMapperExt formPrintConfigMapperExt;
    @Autowired
    private FormService formService;
    @Autowired
    private WpsWebOfficeService wpsWebOfficeService;
    @Autowired
    private DifyClient difyClient;

    /**
     * 创建或更新表单打印配置
     *
     * @param dto 表单打印配置对象
     * @return 创建或更新后的表单打印配置对象
     */
    public FormPrintConfigWithBLOBs createOrUpdate(FormPrintConfigDTO dto) {
        // 创建操作
        FormPrintConfig config = getEntityByFormId(dto.getFormId());
        FormPrintConfigWithBLOBs entity = new FormPrintConfigWithBLOBs();
        if (config != null) {
            // 更新操作
            BeanUtil.copyProperties(dto, entity, "printFields");
            if (dto.getPrintFields() != null) {
                entity.setPrintFields(JsonUtils.serialize(dto.getPrintFields()));
            } else {
                entity.setPrintFields("[]");
            }
            entity.setUpdatedBy(UserUtils.getUserId());
            entity.setUpdateTime(new Date());
            formPrintConfigMapperExt.updateByPrimaryKeySelective(entity);
        } else {
            BeanUtil.copyProperties(dto, entity, "printFields");
            if (dto.getPrintFields() != null) {
                entity.setPrintFields(JsonUtils.serialize(dto.getPrintFields()));
            } else {
                entity.setPrintFields("[]");
            }
            entity.setCreatedBy(UserUtils.getUserId());
            entity.setCreateTime(new Date());
            formPrintConfigMapperExt.insertSelective(entity);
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
        FormPrintConfigExample example = new FormPrintConfigExample();
        example.createCriteria()
                .andFormIdEqualTo(formId);
        example.setOrderByClause("id desc");
        List<FormPrintConfigWithBLOBs> formPrintConfigs = formPrintConfigMapperExt.selectByExampleWithBLOBs(example);
        if (!formPrintConfigs.isEmpty()) {
            return BeanUtil.copyProperties(formPrintConfigs.get(0), FormPrintConfigVO.class);
        } else {
            return null;
        }
    }

    public FormPrintConfigWithBLOBs getEntityByFormId(Long formId) {
        FormPrintConfigExample example = new FormPrintConfigExample();
        example.createCriteria()
                .andFormIdEqualTo(formId);
        example.setOrderByClause("id desc");
        List<FormPrintConfigWithBLOBs> formPrintConfigs = formPrintConfigMapperExt.selectByExampleWithBLOBs(example);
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

    public FormPrintConfigWithBLOBs getEntityByFormCode(String formCode) {
        Form form = formService.getByCode(formCode);
        if (form == null) {
            return null;
        }
        return getEntityByFormId(form.getId());
    }

    public int updateMode(FormPrintConfigModeDTO dto) {
        FormPrintConfigWithBLOBs entity = new FormPrintConfigWithBLOBs();
        FormPrintConfigWithBLOBs config = getEntityByFormId(dto.getFormId());
        if (config != null) {
            entity.setId(config.getId());
            entity.setMode(dto.getMode());
            return formPrintConfigMapperExt.updateByPrimaryKeySelective(entity);
        } else {
            entity.setMode(dto.getMode());
            entity.setCreatedBy(UserUtils.getUserId());
            entity.setCreateTime(new Date());
            return formPrintConfigMapperExt.insertSelective(entity);
        }
    }

    public void createOrUpdate(FormPrintConfigUploadDTO dto) {
        // 创建操作
        Long userId = UserUtils.getUserId();
        FormPrintConfigWithBLOBs upEntity = new FormPrintConfigWithBLOBs();
        FormPrintConfigWithBLOBs _config = getEntityByFormId(dto.getFormId());
        if (_config != null) {
            // 更新操作
            BeanUtil.copyProperties(dto, upEntity);
            upEntity.setId(_config.getId());
            upEntity.setUpdatedBy(userId);
            upEntity.setUpdateTime(new Date());
            formPrintConfigMapperExt.updateByPrimaryKeySelective(upEntity);
        } else {
            BeanUtil.copyProperties(dto, upEntity);
            upEntity.setCreatedBy(userId);
            upEntity.setCreateTime(new Date());
            formPrintConfigMapperExt.insertSelective(upEntity);
        }

        //更新fileWpsId
        FormPrintConfig newConfig = getEntityByFormId(dto.getFormId());
        if (StringUtil.isNotBlank(newConfig.getFileUrl())) {
            updateFileWpsId(userId, newConfig);
        }
    }


    public Integer updateFileWpsId(Long userId, FormPrintConfig entity) {
        if (!"docx".equals(entity.getFileType())) {
            throw new BizException("请上传docx文件");
        }
        CreateFileRequest rq = new CreateFileRequest();
        rq.setFileUrl(entity.getFileUrl());
        rq.setFileName(entity.getFileName());
        rq.setFileSize(entity.getFileSize());
        rq.setFileType(entity.getFileType());
        rq.setUserPermission(buildWpsFileUserPermission(userId));
        CreateFileResponse fileRecord = wpsWebOfficeService.createFileRecord(userId, rq);
        String fileId = fileRecord.getFileId();

        Map<String, Object> map = new HashMap<>();
        map.put("formFields", null);//TODO 待开发
        map.put("fileUrl", entity.getFileUrl());
        WorkflowRequestBody requestBody = WorkflowRequestBody.builder()
                .user("auto").inputs(map).build();
        CompletionResponse response = difyClient.workflowsRunBlocking("*******", requestBody);
        log.info("dify response: {}", response);

        //更新
        FormPrintConfigWithBLOBs upEntity = new FormPrintConfigWithBLOBs();
        upEntity.setId(entity.getId());
        upEntity.setFileWpsId(fileId);
        return formPrintConfigMapperExt.updateByPrimaryKeySelective(upEntity);
    }


    public Integer aiParsesWord(Long formId) {
        Long userId = UserUtils.getUserId();
        FormPrintConfig _entity = getEntityByFormId(formId);
        String fileUrl = _entity.getFileUrl();
        CreateFileRequest request = new CreateFileRequest();
        request.setFileUrl(fileUrl);
        request.setFileType(_entity.getFileType());
        CreateFileResponse fileRecord = wpsWebOfficeService.createFileRecord(userId, request);
        String fileId = fileRecord.getFileId();

        //更新
        FormPrintConfigWithBLOBs upEntity = new FormPrintConfigWithBLOBs();
        upEntity.setId(_entity.getId());
        upEntity.setFileWpsId(fileId);
        return formPrintConfigMapperExt.updateByPrimaryKeySelective(upEntity);
    }

    private UserPermission buildWpsFileUserPermission(Long userId) {
        return UserPermission
                .builder()
                .userId(Convert.toStr(userId))
                .read(true)
                .update(true)
                .download(true)
                .rename(false)
                .history(false)
                .copy(true)
                .print(true)
                .saveAs(true)
                .comment(true)
                .build();
    }

    public UploadResultInfo print(FormPrintDTO dto) throws IOException {
        FormPrintConfig config = null;
        if (StringUtil.isNotBlank(dto.getFormCode())) {
            config = getEntityByFormCode(dto.getFormCode());
        } else if (dto.getFormId() != null) {
            config = getEntityByFormId(dto.getFormId());
        }
        if (config == null) {
            throw new BizException("未找到打印配置");
        }
        if (StringUtil.isBlank(config.getFileWpsId())) {
            throw new BizException("未找到wpsId打印文件");
        }
        String fileName = config.getFileName();
        String fileType = config.getFileType();
        if (StringUtil.isBlank(fileName)) {
            throw new BizException("未找到文件名");
        }
        if (StringUtil.isBlank(fileType)) {
            throw new BizException("未找到文件类型");
        }
        if (!fileType.trim().equalsIgnoreCase("docx")) {
            throw new BizException("只支持docx文件");
        }
        String exportUrl = wpsWebOfficeService.getExportUrl(config.getFileWpsId());

        byte[] bytes = FileUtils.downloadByteFromUrl(exportUrl);
        try (WordTemplateProcessor processor = new WordTemplateProcessor(new ByteArrayInputStream(bytes))) {
            processor.push(dto.getData());
            XWPFDocument docx = processor.getDocx();
            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                docx.write(baos);
                return OssUtils.uploadFileByte(baos.toByteArray(), fileName, fileType);
            }
        }
    }
}