package org.dromara.ai.service.core;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;
import org.dromara.ai.api.enums.AiGenerateMode;
import org.dromara.ai.service.config.AiImageProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AI图片生成器工厂
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AiImageGeneratorFactory {

    private final Map<String, AiImageGenerator> generators = new ConcurrentHashMap<>();
    private final AiImageProperties properties;

    /**
     * 注册生成器
     */
    public void registerGenerator(AiImageGenerator generator) {
        generators.put(generator.getType(), generator);
        log.info("注册AI图片生成器：{}", generator.getType());
    }

    /**
     * 获取生成器
     */
    public AiImageGenerator getGenerator(String mode) {
        AiGenerateMode generateMode = AiGenerateMode.getByCode(mode);

        // 根据模式选择合适的生成器
        switch (generateMode) {
            case LOCAL:
                AiImageGenerator localGenerator = generators.get("STABLE_DIFFUSION");
                if (localGenerator != null && localGenerator.isAvailable()) {
                    return localGenerator;
                }
                log.warn("本地模型不可用，尝试使用云服务");
                // 降级到云服务
                break;
            case CLOUD:
                AiImageGenerator cloudGenerator = generators.get("ALIYUN_WANXIANG");
                if (cloudGenerator != null && cloudGenerator.isAvailable()) {
                    return cloudGenerator;
                }
                log.warn("云服务不可用，尝试使用本地模型");
                // 降级到本地模型
                break;
        }

        // 如果指定模式不可用，尝试其他可用生成器
        for (AiImageGenerator generator : generators.values()) {
            if (generator.isAvailable()) {
                log.info("使用备用生成器：{}", generator.getType());
                return generator;
            }
        }

        throw new RuntimeException("无可用的AI图片生成器");
    }

    /**
     * 获取可用生成器列表
     */
    public List<AiImageGenerator> getAvailableGenerators() {
        return generators.values().stream()
                .filter(AiImageGenerator::isAvailable)
                .toList();
    }

    /**
     * 检查生成器是否可用
     */
    public boolean isGeneratorAvailable(String type) {
        AiImageGenerator generator = generators.get(type);
        return generator != null && generator.isAvailable();
    }
}
