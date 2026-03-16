package org.dromara.ai.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.dromara.ai.service.domain.AiImage;
import org.apache.ibatis.annotations.Mapper;

/**
 * AI图片生成记录Mapper
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Mapper
public interface AiImageMapper extends BaseMapper<AiImage> {

}
