package org.dromara.ai.service.core.local;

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
import java.util.concurrent.TimeUnit;

/**
 * Stable Diffusion本地模型生成器
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class StableDiffusionGenerator implements AiImageGenerator {

    private final AiImageProperties properties;
    private final OkHttpClient httpClient;

    @Override
    public AiImageVO generateImage(AiImageGenerateDTO dto) {
        AiImageVO result = new AiImageVO();
        result.setStatus(AiImageStatus.PROCESSING.getCode());
        result.setCreateTime(LocalDateTime.now());
        result.setGenerateMode("LOCAL");
        result.setModelName(getModelName(dto.getModelName()));

        try {
            long startTime = System.currentTimeMillis();

            // 构建请求参数
            Map<String, Object> params = buildGenerateParams(dto);

            // 发送生成请求
            String imageBase64 = sendGenerateRequest(params);

            if (StrUtil.isBlank(imageBase64)) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("生成图片失败：未获取到图片数据");
                return result;
            }

            // 解码图片
            byte[] imageBytes = Base64.getDecoder().decode(imageBase64);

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

            log.info("Stable Diffusion生成图片成功，耗时：{}ms", generateTime);

        } catch (Exception e) {
            log.error("Stable Diffusion生成图片失败", e);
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
        result.setGenerateMode("LOCAL");
        result.setModelName(getModelName(dto.getModelName()));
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
            String imageBase64 = sendEditRequest(params);

            if (StrUtil.isBlank(imageBase64)) {
                result.setStatus(AiImageStatus.FAIL.getCode());
                result.setErrorMessage("编辑图片失败：未获取到图片数据");
                return result;
            }

            // 解码图片
            byte[] imageBytes = Base64.getDecoder().decode(imageBase64);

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

            log.info("Stable Diffusion编辑图片成功，耗时：{}ms", generateTime);

        } catch (Exception e) {
            log.error("Stable Diffusion编辑图片失败", e);
            result.setStatus(AiImageStatus.FAIL.getCode());
            result.setErrorMessage("编辑图片失败：" + e.getMessage());
        }

        return result;
    }

    @Override
    public String getType() {
        return "STABLE_DIFFUSION";
    }

    @Override
    public boolean isAvailable() {
        try {
            String url = properties.getLocalModel().getSdApiUrl() + "/sdapi/v1/memory";
            Request request = new Request.Builder()
                    .url(url)
                    .get()
                    .build();

            Response response = httpClient.newCall(request).execute();
            return response.isSuccessful();
        } catch (Exception e) {
            log.warn("Stable Diffusion服务不可用：{}", e.getMessage());
            return false;
        }
    }

    private Map<String, Object> buildGenerateParams(AiImageGenerateDTO dto) {
        Map<String, Object> params = new HashMap<>();
        params.put("prompt", dto.getPrompt());
        params.put("negative_prompt", dto.getNegativePrompt());
        params.put("width", dto.getWidth());
        params.put("height", dto.getHeight());
        params.put("steps", dto.getSteps());
        params.put("cfg_scale", dto.getCfgScale());
        params.put("sampler_name", dto.getSampler());

        if (dto.getSeed() != null) {
            params.put("seed", dto.getSeed());
            params.put("restore_faces", false);
            params.put("tiling", false);
        }

        // 默认参数
        params.put("batch_size", 1);
        params.put("n_iter", 1);
        params.put("restore_faces", false);
        params.put("tiling", false);
        params.put("override_settings_restore_afterwards", true);

        return params;
    }

    private Map<String, Object> buildEditParams(AiImageEditDTO dto, byte[] originalImage) throws IOException {
        Map<String, Object> params = new HashMap<>();
        params.put("prompt", dto.getEditPrompt());
        params.put("steps", dto.getSteps());
        params.put("cfg_scale", dto.getCfgScale());

        // 编码原图
        String imageBase64 = Base64.getEncoder().encodeToString(originalImage);
        params.put("init_images", new String[]{imageBase64});

        // 如果有蒙版
        if (StrUtil.isNotBlank(dto.getMaskImageUrl())) {
            byte[] maskImage = ImageUtils.downloadImage(dto.getMaskImageUrl());
            if (maskImage != null) {
                String maskBase64 = Base64.getEncoder().encodeToString(maskImage);
                params.put("mask", maskBase64);
            }
        }

        // 如果有编辑区域
        if (dto.getX() != null && dto.getY() != null && dto.getWidth() != null && dto.getHeight() != null) {
            params.put("inpainting_fill", 1);
            params.put("inpainting_mask_invert", 0);
            params.put("inpainting_full_res", true);
            params.put("inpainting_full_res_padding", 32);
        }

        return params;
    }

    private String sendGenerateRequest(Map<String, Object> params) throws IOException {
        String url = properties.getLocalModel().getSdApiUrl() + "/sdapi/v1/txt2img";

        RequestBody body = RequestBody.create(
                MediaType.parse("application/json"),
                JSONUtil.toJsonStr(params)
        );

        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            String responseBody = response.body().string();
            Map<String, Object> responseMap = JSONUtil.toBean(responseBody, Map.class);

            // 获取生成的图片
            java.util.List<String> images = (java.util.List<String>) responseMap.get("images");
            if (images != null && !images.isEmpty()) {
                return images.get(0);
            }
        }

        return null;
    }

    private String sendEditRequest(Map<String, Object> params) throws IOException {
        String url = properties.getLocalModel().getSdApiUrl() + "/sdapi/v1/img2img";

        RequestBody body = RequestBody.create(
                MediaType.parse("application/json"),
                JSONUtil.toJsonStr(params)
        );

        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            String responseBody = response.body().string();
            Map<String, Object> responseMap = JSONUtil.toBean(responseBody, Map.class);

            // 获取编辑的图片
            java.util.List<String> images = (java.util.List<String>) responseMap.get("images");
            if (images != null && !images.isEmpty()) {
                return images.get(0);
            }
        }

        return null;
    }

    private String getModelName(String modelName) {
        if (StrUtil.isNotBlank(modelName)) {
            return modelName;
        }
        return properties.getLocalModel().getDefaultModel();
    }
}
