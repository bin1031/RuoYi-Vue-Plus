package org.dromara.ai.service.utils;

import cn.hutool.core.io.IoUtil;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.TimeUnit;

/**
 * 图片工具类
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Slf4j
public class ImageUtils {

    private static final OkHttpClient HTTP_CLIENT = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build();

    /**
     * 下载图片
     *
     * @param imageUrl 图片URL
     * @return 图片字节数组
     */
    public static byte[] downloadImage(String imageUrl) {
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            return null;
        }

        try {
            // 如果是本地临时文件，直接读取
            if (imageUrl.startsWith("/tmp/") || imageUrl.contains("temp")) {
                return java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(imageUrl));
            }

            // 网络图片下载
            Request request = new Request.Builder()
                    .url(imageUrl)
                    .get()
                    .build();

            try (Response response = HTTP_CLIENT.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    log.warn("下载图片失败：{} {}", response.code(), imageUrl);
                    return null;
                }

                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                InputStream inputStream = response.body().byteStream();
                IoUtil.copy(inputStream, outputStream);
                return outputStream.toByteArray();
            }
        } catch (Exception e) {
            log.error("下载图片异常：" + imageUrl, e);
            return null;
        }
    }

    /**
     * 生成缩略图
     *
     * @param imageBytes 原图片字节数组
     * @param width 缩略图宽度
     * @param height 缩略图高度
     * @return 缩略图字节数组
     */
    public static byte[] generateThumbnail(byte[] imageBytes, int width, int height) {
        try {
            // 使用Thumbnailator生成缩略图
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            net.coobird.thumbnailator.Thumbnails.of(new java.io.ByteArrayInputStream(imageBytes))
                    .size(width, height)
                    .outputFormat("PNG")
                    .toOutputStream(outputStream);
            return outputStream.toByteArray();
        } catch (Exception e) {
            log.error("生成缩略图失败", e);
            return null;
        }
    }

    /**
     * 获取图片格式
     *
     * @param imageBytes 图片字节数组
     * @return 图片格式
     */
    public static String getImageFormat(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length < 8) {
            return "unknown";
        }

        // PNG
        if (imageBytes[0] == (byte) 0x89 && imageBytes[1] == (byte) 0x50) {
            return "png";
        }

        // JPEG
        if (imageBytes[0] == (byte) 0xFF && imageBytes[1] == (byte) 0xD8) {
            return "jpg";
        }

        // GIF
        if (imageBytes[0] == (byte) 0x47 && imageBytes[1] == (byte) 0x49) {
            return "gif";
        }

        // BMP
        if (imageBytes[0] == (byte) 0x42 && imageBytes[1] == (byte) 0x4D) {
            return "bmp";
        }

        return "unknown";
    }

    /**
     * 验证图片字节数组
     *
     * @param imageBytes 图片字节数组
     * @return 是否有效
     */
    public static boolean isValidImage(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length < 8) {
            return false;
        }

        String format = getImageFormat(imageBytes);
        return !"unknown".equals(format);
    }
}
