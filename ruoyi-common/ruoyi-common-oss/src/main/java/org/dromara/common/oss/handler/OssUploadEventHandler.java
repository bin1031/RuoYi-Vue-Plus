package org.dromara.common.oss.handler;

import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.event.OssUploadEvent;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.oss.entity.SysOssExt;
import org.dromara.common.oss.entity.UploadResult;

/**
 * OSS 上传事件处理器
 * 用于在文件上传完成后发布事件，方便业务系统监听
 *
 * @author AprilWind
 */
@Slf4j
public class OssUploadEventHandler {

    /**
     * 上传完成后处理事件
     *
     * @param configKey    OSS 服务配置标识
     * @param uploadResult 上传结果
     * @param ext1         扩展信息
     */
    public void uploadHandler(String configKey, UploadResult uploadResult, SysOssExt ext1) {
        OssUploadEvent uploadEvent = new OssUploadEvent();
        uploadEvent.setOssId(uploadResult.getOssId());
        uploadEvent.setUrl(uploadResult.getUrl());
        uploadEvent.setFileName(uploadResult.getFilename());
        uploadEvent.setService(configKey);
        uploadEvent.setFileSuffix(uploadResult.getFileSuffix());
        uploadEvent.setOriginalName(uploadResult.getOriginalName());
        uploadEvent.setExt1(JsonUtils.toJsonString(ext1));
        SpringUtils.context().publishEvent(uploadEvent);
    }

}
