package org.dromara.ai.service.core;

import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;

/**
 * AI图片生成器接口
 *
 * @author AI架构师
 * @since 2026-03-16
 */
public interface AiImageGenerator {

    /**
     * 生成图片
     *
     * @param dto 生成参数
     * @return 生成结果
     */
    AiImageVO generateImage(AiImageGenerateDTO dto);

    /**
     * 编辑图片
     *
     * @param dto 编辑参数
     * @return 编辑结果
     */
    AiImageVO editImage(AiImageEditDTO dto);

    /**
     * 获取生成器类型
     *
     * @return 生成器类型
     */
    String getType();

    /**
     * 检查是否可用
     *
     * @return 是否可用
     */
    boolean isAvailable();
}
