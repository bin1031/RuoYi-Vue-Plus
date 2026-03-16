package org.dromara.ai.service.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;
import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.dto.query.AiImagePageQueryDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;
import org.dromara.ai.api.enums.AiImageStatus;
import org.dromara.ai.service.config.AiImageProperties;
import org.dromara.ai.service.core.AiImageGenerator;
import org.dromara.ai.service.core.AiImageGeneratorFactory;
import org.dromara.ai.service.domain.AiImage;
import org.dromara.ai.service.mapper.AiImageMapper;
import org.dromara.ai.service.service.IAiImageService;
import org.dromara.ai.service.utils.ImageUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.oss.core.OssClient;
import org.dromara.common.oss.entity.UploadResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * AI图片生成服务实现
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AiImageServiceImpl implements IAiImageService {

    private final AiImageGeneratorFactory generatorFactory;
    private final AiImageMapper aiImageMapper;
    private final AiImageProperties properties;
    private final OssClient ossClient;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AiImageVO generateImage(AiImageGenerateDTO dto) {
        log.info("开始生成图片，描述：{}，尺寸：{}x{}，模式：{}",
                dto.getPrompt(), dto.getWidth(), dto.getHeight(), dto.getGenerateMode());

        // 选择生成器
        AiImageGenerator generator = generatorFactory.getGenerator(dto.getGenerateMode());
        log.info("使用生成器：{}", generator.getType());

        // 生成图片
        AiImageVO result = generator.generateImage(dto);

        // 上传图片到OSS
        if (AiImageStatus.SUCCESS.getCode().equals(result.getStatus())) {
            uploadImageToOss(result);
        }

        // 保存记录到数据库
        saveAiImageRecord(result);

        log.info("图片生成完成，状态：{}，耗时：{}ms", result.getStatus(), result.getGenerateTime());
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AiImageVO editImage(AiImageEditDTO dto) {
        log.info("开始编辑图片，原图：{}，描述：{}，模式：{}",
                dto.getOriginalImageUrl(), dto.getEditPrompt(), dto.getEditMode());

        // 选择生成器
        AiImageGenerator generator = generatorFactory.getGenerator(dto.getEditMode());
        log.info("使用生成器：{}", generator.getType());

        // 编辑图片
        AiImageVO result = generator.editImage(dto);

        // 上传图片到OSS
        if (AiImageStatus.SUCCESS.getCode().equals(result.getStatus())) {
            uploadImageToOss(result);
        }

        // 保存记录到数据库
        saveAiImageRecord(result);

        log.info("图片编辑完成，状态：{}，耗时：{}ms", result.getStatus(), result.getGenerateTime());
        return result;
    }

    @Override
    public TableDataInfo<AiImageVO> getImagePage(AiImagePageQueryDTO queryDTO) {
        // 构建查询条件
        LambdaQueryWrapper<AiImage> wrapper = new LambdaQueryWrapper<>();

        if (StrUtil.isNotBlank(queryDTO.getPromptKeyword())) {
            wrapper.like(AiImage::getPrompt, queryDTO.getPromptKeyword());
        }
        if (StrUtil.isNotBlank(queryDTO.getGenerateMode())) {
            wrapper.eq(AiImage::getGenerateMode, queryDTO.getGenerateMode());
        }
        if (StrUtil.isNotBlank(queryDTO.getModelName())) {
            wrapper.eq(AiImage::getModelName, queryDTO.getModelName());
        }
        if (StrUtil.isNotBlank(queryDTO.getStatus())) {
            wrapper.eq(AiImage::getStatus, queryDTO.getStatus());
        }
        if (StrUtil.isNotBlank(queryDTO.getCreateBy())) {
            wrapper.eq(AiImage::getCreateBy, queryDTO.getCreateBy());
        }
        if (queryDTO.getBeginTime() != null) {
            wrapper.ge(AiImage::getCreateTime, queryDTO.getBeginTime());
        }
        if (queryDTO.getEndTime() != null) {
            wrapper.le(AiImage::getCreateTime, queryDTO.getEndTime());
        }

        // 按创建时间倒序
        wrapper.orderByDesc(AiImage::getCreateTime);

        // 执行分页查询
        Page<AiImage> page = aiImageMapper.selectPage(queryDTO.build(), wrapper);

        // 转换VO
        List<AiImageVO> voList = page.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        TableDataInfo<AiImageVO> tableDataInfo = new TableDataInfo<>();
        tableDataInfo.setRows(voList);
        tableDataInfo.setTotal(page.getTotal());
        return tableDataInfo;
    }

    @Override
    public AiImageVO getImageById(Long id) {
        AiImage aiImage = aiImageMapper.selectById(id);
        if (aiImage == null) {
            return null;
        }
        return convertToVO(aiImage);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteImage(Long id) {
        AiImage aiImage = aiImageMapper.selectById(id);
        if (aiImage == null) {
            return;
        }

        // 删除OSS图片文件
        deleteOssImage(aiImage.getImageUrl());
        if (StrUtil.isNotBlank(aiImage.getThumbnailUrl())) {
            deleteOssImage(aiImage.getThumbnailUrl());
        }

        // 删除数据库记录
        aiImageMapper.deleteById(id);
        log.info("删除AI图片记录：{}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatchImages(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }

        // 查询所有记录
        List<AiImage> aiImages = aiImageMapper.selectBatchIds(ids);

        // 删除OSS图片文件
        for (AiImage aiImage : aiImages) {
            deleteOssImage(aiImage.getImageUrl());
            if (StrUtil.isNotBlank(aiImage.getThumbnailUrl())) {
                deleteOssImage(aiImage.getThumbnailUrl());
            }
        }

        // 批量删除数据库记录
        aiImageMapper.deleteBatchIds(ids);
        log.info("批量删除AI图片记录：{}", ids);
    }

    /**
     * 上传图片到OSS
     */
    private void uploadImageToOss(AiImageVO result) {
        try {
            String tempFilePath = result.getImageUrl();
            File tempFile = new File(tempFilePath);

            if (!tempFile.exists()) {
                log.error("临时图片文件不存在：{}", tempFilePath);
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("上传图片失败：临时文件不存在");
                return;
            }

            // 生成OSS路径
            String fileName = generateFileName(result);
            String ossPath = properties.getStorage().getPathPrefix() + fileName;

            // 上传原图
            try (FileInputStream inputStream = new FileInputStream(tempFile)) {
                UploadResult uploadResult = ossClient.upload(ossPath, inputStream);
                result.setImageUrl(uploadResult.getUrl());
                log.info("上传原图到OSS成功：{}", uploadResult.getUrl());
            }

            // 生成并上传缩略图
            if (properties.getStorage().getGenerateThumbnail()) {
                byte[] thumbnailBytes = ImageUtils.generateThumbnail(
                        java.nio.file.Files.readAllBytes(tempFile.toPath()),
                        properties.getStorage().getThumbnailWidth(),
                        properties.getStorage().getThumbnailHeight()
                );

                if (thumbnailBytes != null) {
                    String thumbnailFileName = "thumb_" + fileName;
                    String thumbnailOssPath = properties.getStorage().getPathPrefix() + thumbnailFileName;

                    try (ByteArrayInputStream thumbnailInputStream = new ByteArrayInputStream(thumbnailBytes)) {
                        UploadResult thumbnailResult = ossClient.upload(thumbnailOssPath, thumbnailInputStream);
                        result.setThumbnailUrl(thumbnailResult.getUrl());
                        log.info("上传缩略图到OSS成功：{}", thumbnailResult.getUrl());
                    }
                }
            }

            // 删除临时文件
            tempFile.delete();

        } catch (Exception e) {
            log.error("上传图片到OSS失败", e);
            result.setStatus(AiImageStatus.FAIL.getCode());
            result.setErrorMessage("上传图片失败：" + e.getMessage());
        }
    }

    /**
     * 删除OSS图片
     */
    private void deleteOssImage(String imageUrl) {
        try {
            if (StrUtil.isBlank(imageUrl)) {
                return;
            }

            // 提取OSS路径
            String ossPath = extractOssPath(imageUrl);
            if (StrUtil.isNotBlank(ossPath)) {
                ossClient.delete(ossPath);
                log.info("删除OSS图片：{}", ossPath);
            }
        } catch (Exception e) {
            log.error("删除OSS图片失败：{}", imageUrl, e);
        }
    }

    /**
     * 保存AI图片记录
     */
    private void saveAiImageRecord(AiImageVO result) {
        try {
            AiImage aiImage = new AiImage();
            BeanUtil.copyProperties(result, aiImage);
            aiImage.setCreateTime(LocalDateTime.now());
            aiImage.setCreateBy("system"); // TODO: 获取当前用户

            aiImageMapper.insert(aiImage);
            result.setId(aiImage.getId());
            log.info("保存AI图片记录：{}", aiImage.getId());
        } catch (Exception e) {
            log.error("保存AI图片记录失败", e);
        }
    }

    /**
     * 转换VO
     */
    private AiImageVO convertToVO(AiImage aiImage) {
        AiImageVO vo = new AiImageVO();
        BeanUtil.copyProperties(aiImage, vo);
        return vo;
    }

    /**
     * 生成文件名
     */
    private String generateFileName(AiImageVO result) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String mode = result.getGenerateMode().toLowerCase();
        String model = result.getModelName().replaceAll("[^a-zA-Z0-9]", "_");
        return String.format("%s_%s_%s_%dx%d.png",
                mode, model, timestamp, result.getWidth(), result.getHeight());
    }

    /**
     * 提取OSS路径
     */
    private String extractOssPath(String imageUrl) {
        if (StrUtil.isBlank(imageUrl)) {
            return null;
        }

        // 根据配置的存储路径前缀提取
        String pathPrefix = properties.getStorage().getPathPrefix();
        int index = imageUrl.lastIndexOf(pathPrefix);
        if (index != -1) {
            return imageUrl.substring(index);
        }

        return null;
    }
}
