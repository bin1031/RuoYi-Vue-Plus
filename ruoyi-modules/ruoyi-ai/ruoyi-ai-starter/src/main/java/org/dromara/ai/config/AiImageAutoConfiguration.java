package org.dromara.ai.config;

import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import org.dromara.ai.service.config.AiImageProperties;
import org.dromara.ai.service.core.AiImageGenerator;
import org.dromara.ai.service.core.AiImageGeneratorFactory;
import org.dromara.ai.service.core.cloud.AliyunWanxiangGenerator;
import org.dromara.ai.service.core.local.StableDiffusionGenerator;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.util.concurrent.TimeUnit;

/**
 * AI图片生成自动配置
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@AutoConfiguration
@EnableConfigurationProperties(AiImageProperties.class)
@ComponentScan(basePackages = "org.dromara.ai.service")
@RequiredArgsConstructor
public class AiImageAutoConfiguration {

    /**
     * HTTP客户端
     */
    @Bean
    @ConditionalOnMissingBean
    public OkHttpClient okHttpClient() {
        return new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();
    }

    /**
     * Stable Diffusion生成器
     */
    @Bean
    public StableDiffusionGenerator stableDiffusionGenerator(
            AiImageProperties properties,
            OkHttpClient okHttpClient) {
        return new StableDiffusionGenerator(properties, okHttpClient);
    }

    /**
     * 阿里云通义万相生成器
     */
    @Bean
    public AliyunWanxiangGenerator aliyunWanxiangGenerator(
            AiImageProperties properties,
            OkHttpClient okHttpClient) {
        return new AliyunWanxiangGenerator(properties, okHttpClient);
    }

    /**
     * AI图片生成器工厂
     */
    @Bean
    public AiImageGeneratorFactory aiImageGeneratorFactory(
            AiImageProperties properties,
            List<AiImageGenerator> generators) {
        AiImageGeneratorFactory factory = new AiImageGeneratorFactory(properties);

        // 注册所有生成器
        for (AiImageGenerator generator : generators) {
            factory.registerGenerator(generator);
        }

        return factory;
    }
}
