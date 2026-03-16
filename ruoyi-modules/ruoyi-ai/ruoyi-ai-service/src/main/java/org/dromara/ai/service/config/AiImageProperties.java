package org.dromara.ai.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * AI图片生成配置属性
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Data
@Component
@ConfigurationProperties(prefix = "ai.image")
public class AiImageProperties {

    /**
     * 默认生成模式：LOCAL/CLOUD
     */
    private String defaultMode = "LOCAL";

    /**
     * 本地模型配置
     */
    private LocalModel localModel = new LocalModel();

    /**
     * 云服务配置
     */
    private CloudService cloudService = new CloudService();

    /**
     * 图片存储配置
     */
    private Storage storage = new Storage();

    /**
     * 限流配置
     */
    private RateLimit rateLimit = new RateLimit();

    /**
     * 缓存配置
     */
    private Cache cache = new Cache();

    @Data
    public static class LocalModel {
        /**
         * Stable Diffusion API地址
         */
        private String sdApiUrl = "http://localhost:7860";

        /**
         * 默认模型名称
         */
        private String defaultModel = "stable-diffusion-v1-5";

        /**
         * 超时时间（秒）
         */
        private Integer timeout = 60;

        /**
         * 最大并发数
         */
        private Integer maxConcurrency = 3;

        /**
         * 模型映射配置
         */
        private Map<String, String> modelMapping;
    }

    @Data
    public static class CloudService {
        /**
         * 云服务提供商：ALIYUN/BAIDU/TENCENT
         */
        private String provider = "ALIYUN";

        /**
         * API密钥
         */
        private String apiKey;

        /**
         * 密钥
         */
        private String secretKey;

        /**
         * 区域
         */
        private String region = "cn-shanghai";

        /**
         * 超时时间（秒）
         */
        private Integer timeout = 60;

        /**
         * 最大并发数
         */
        private Integer maxConcurrency = 5;
    }

    @Data
    public static class Storage {
        /**
         * 存储桶名称
         */
        private String bucketName = "ai-images";

        /**
         * 存储路径前缀
         */
        private String pathPrefix = "ai/image/";

        /**
         * 是否生成缩略图
         */
        private Boolean generateThumbnail = true;

        /**
         * 缩略图宽度
         */
        private Integer thumbnailWidth = 200;

        /**
         * 缩略图高度
         */
        private Integer thumbnailHeight = 200;
    }

    @Data
    public static class RateLimit {
        /**
         * 是否启用限流
         */
        private Boolean enabled = true;

        /**
         * 每秒最大请求数
         */
        private Integer maxRequestsPerSecond = 10;

        /**
         * 每分钟最大请求数
         */
        private Integer maxRequestsPerMinute = 100;

        /**
         * 每小时最大请求数
         */
        private Integer maxRequestsPerHour = 500;
    }

    @Data
    public static class Cache {
        /**
         * 是否启用缓存
         */
        private Boolean enabled = true;

        /**
         * 缓存过期时间（分钟）
         */
        private Integer expireMinutes = 60;

        /**
         * 最大缓存数量
         */
        private Integer maxCacheSize = 1000;
    }
}
