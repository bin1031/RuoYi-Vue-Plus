package org.dromara.ai.service.core.cloud;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;
import org.dromara.ai.api.enums.AiImageStatus;
import org.dromara.ai.service.config.AiImageProperties;
import org.dromara.ai.service.core.AiImageGenerator;
import org.dromara.ai.service.utils.ImageUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * 阿里云通义万相云服务生成器
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AliyunWanxiangGenerator implements AiImageGenerator {

    private final AiImageProperties properties;
    private final OkHttpClient httpClient;

    private static final String API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text2image/image-synthesis";
    private static final String EDIT_API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/image2image/image-synthesis";

    @Override
    public AiImageVO generateImage(AiImageGenerateDTO dto) {
        AiImageVO result = new AiImageVO();
        result.setStatus(AiImageStatus.PROCESSING.getCode());
        result.setCreateTime(LocalDateTime.now());
        result.setGenerateMode("CLOUD");
        result.setModelName("wanxiang-v1");

        try {
            long startTime = System.currentTimeMillis();

            // 构建请求参数
            Map<String, Object> params = buildGenerateParams(dto);

            // 发送生成请求
            String imageUrl = sendGenerateRequest(params);

            if (StrUtil.isBlank(imageUrl)) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("生成图片失败：未获取到图片URL");
                return result;
            }

            // 下载图片
            byte[] imageBytes = ImageUtils.downloadImage(imageUrl);
            if (imageBytes == null) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("下载生成图片失败");
                return result;
            }

            // 设置图片信息
            result.setWidth(dto.getWidth());
            result.setHeight(dto.getHeight());
            result.setFileSize((long) imageBytes.length);
            result.setFileFormat("png");
            result.setPrompt(dto.getPrompt());
            result.setNegativePrompt(dto.getNegativePrompt());
            result.setGenerateParams(JSONUtil.toJsonStr(params));

            // 计算生成时间
            long generateTime = System.currentTimeMillis() - startTime;
            result.setGenerateTime(generateTime);

            // 保存图片到临时文件，后续会上传到OSS
            String tempFileName = "ai_generate_" + System.currentTimeMillis() + ".png";
            String tempFilePath = FileUtils.getTempPath() + "/" + tempFileName;
            FileUtils.writeBytes(tempFilePath, imageBytes);
            result.setImageUrl(tempFilePath); // 临时路径，后续会替换为OSS URL

            result.setStatus(AiImageStatus.SUCCESS.getCode());

            log.info("阿里云通义万相生成图片成功，耗时：{}ms", generateTime);

        } catch (Exception e) {
            log.error("阿里云通义万相生成图片失败", e);
            result.setStatus(AiImageStatus.FAIL.getCode());
            result.setErrorMessage("生成图片失败：" + e.getMessage());
        }

        return result;
    }

    @Override
    public AiImageVO editImage(AiImageEditDTO dto) {
        AiImageVO result = new AiImageVO();
        result.setStatus(AiImageStatus.PROCESSING.getCode());
        result.setCreateTime(LocalDateTime.now());
        result.setGenerateMode("CLOUD");
        result.setModelName("wanxiang-edit-v1");
        result.setOriginalImageUrl(dto.getOriginalImageUrl());

        try {
            long startTime = System.currentTimeMillis();

            // 下载原图
            byte[] originalImage = ImageUtils.downloadImage(dto.getOriginalImageUrl());
            if (originalImage == null) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("下载原图失败");
                return result;
            }

            // 构建请求参数
            Map<String, Object> params = buildEditParams(dto, originalImage);

            // 发送编辑请求
            String imageUrl = sendEditRequest(params);

            if (StrUtil.isBlank(imageUrl)) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("编辑图片失败：未获取到图片URL");
                return result;
            }

            // 下载图片
            byte[] imageBytes = ImageUtils.downloadImage(imageUrl);
            if (imageBytes == null) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("下载编辑图片失败");
                return result;
            }

            // 设置图片信息
            result.setWidth(dto.getWidth());
            result.setHeight(dto.getHeight());
            result.setFileSize((long) imageBytes.length);
            result.setFileFormat("png");
            result.setPrompt(dto.getEditPrompt());
            result.setGenerateParams(JSONUtil.toJsonStr(params));

            // 计算生成时间
            long generateTime = System.currentTimeMillis() - startTime;
            result.setGenerateTime(generateTime);

            // 保存图片到临时文件
            String tempFileName = "ai_edit_" + System.currentTimeMillis() + ".png";
            String tempFilePath = FileUtils.getTempPath() + "/" + tempFileName;
            FileUtils.writeBytes(tempFilePath, imageBytes);
            result.setImageUrl(tempFilePath); // 临时路径，后续会替换为OSS URL

            result.setStatus(AiImageStatus.SUCCESS.getCode());

            log.info("阿里云通义万相编辑图片成功，耗时：{}ms", generateTime);

        } catch (Exception e) {
            log.error("阿里云通义万相编辑图片失败", e);
            result.setStatus(AiImageStatus.FAIL.getCode());
            result.setErrorMessage("编辑图片失败：" + e.getMessage());
        }

        return result;
    }

    @Override
    public String getType() {
        return "ALIYUN_WANXIANG";
    }

    @Override
    public boolean isAvailable() {
        return StrUtil.isNotBlank(properties.getCloudService().getApiKey());
    }

    private Map<String, Object> buildGenerateParams(AiImageGenerateDTO dto) {
        Map<String, Object> params = new HashMap<>();

        Map<String, Object> input = new HashMap<>();
        input.put("prompt", dto.getPrompt());
        if (StrUtil.isNotBlank(dto.getNegativePrompt())) {
            input.put("negative_prompt", dto.getNegativePrompt());
        }
        input.put("size", dto.getWidth() + "x" + dto.getHeight());

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("n", 1);
        if (dto.getSteps() != null) {
            parameters.put("steps", dto.getSteps());
        }
        if (dto.getCfgScale() != null) {
            parameters.put("guidance_scale", dto.getCfgScale());
        }
        if (dto.getSeed() != null) {
            parameters.put("seed", dto.getSeed());
        }
        if (StrUtil.isNotBlank(dto.getSampler())) {
            parameters.put("sampler", dto.getSampler());
        }

        params.put("model", "wanx-v1");
        params.put("input", input);
        params.put("parameters", parameters);

        return params;
    }

    private Map<String, Object> buildEditParams(AiImageEditDTO dto, byte[] originalImage) {
        Map<String, Object> params = new HashMap<>();

        // 编码原图
        String imageBase64 = Base64.getEncoder().encodeToString(originalImage);

        Map<String, Object> input = new HashMap<>();
        input.put("image", imageBase64);
        input.put("prompt", dto.getEditPrompt());
        if (StrUtil.isNotBlank(dto.getMaskImageUrl())) {
            byte[] maskImage = ImageUtils.downloadImage(dto.getMaskImageUrl());
            if (maskImage != null) {
                String maskBase64 = Base64.getEncoder().encodeToString(maskImage);
                input.put("mask", maskBase64);
            }
        }

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("n", 1);
        if (dto.getSteps() != null) {
            parameters.put("steps", dto.getSteps());
        }
        if (dto.getCfgScale() != null) {
            parameters.put("guidance_scale", dto.getCfgScale());
        }

        params.put("model", "wanx-image-to-image-v1");
        params.put("input", input);
        params.put("parameters", parameters);

        return params;
    }

    private String sendGenerateRequest(Map<String, Object> params) throws IOException {
        RequestBody body = RequestBody.create(
                MediaType.parse("application/json"),
                JSONUtil.toJsonStr(params)
        );

        Request request = new Request.Builder()
                .url(API_URL)
                .addHeader("Authorization", "Bearer " + properties.getCloudService().getApiKey())
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("API调用失败：" + response.code() + " " + response.message());
            }

            String responseBody = response.body().string();
            Map<String, Object> responseMap = JSONUtil.toBean(responseBody, Map.class);

            // 解析返回的图片URL
            Map<String, Object> output = (Map<String, Object>) responseMap.get("output");
            if (output != null) {
                java.util.List<String> imageUrls = (java.util.List<String>) output.get("results");
                if (imageUrls != null && !imageUrls.isEmpty()) {
                    return imageUrls.get(0);
                }
            }
        }

        return null;
    }

    private String sendEditRequest(Map<String, Object> params) throws IOException {
        RequestBody body = RequestBody.create(
                MediaType.parse("application/json"),
                JSONUtil.toJsonStr(params)
        );

        Request request = new Request.Builder()
                .url(EDIT_API_URL)
                .addHeader("Authorization", "Bearer " + properties.getCloudService().getApiKey())
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("API调用失败：" + response.code() + " " + response.message());
            }

            String responseBody = response.body().string();
            Map<String, Object> responseMap = JSONUtil.toBean(responseBody, Map.class);

            // 解析返回的图片URL
            Map<String, Object> output = (Map<String, Object>) responseMap.get("output");
            if (output != null) {
                java.util.List<String> imageUrls = (java.util.List<String>) output.get("results");
                if (imageUrls != null && !imageUrls.isEmpty()) {
                    return imageUrls.get(0);
                }
            }
        }

        return null;
    }
}
