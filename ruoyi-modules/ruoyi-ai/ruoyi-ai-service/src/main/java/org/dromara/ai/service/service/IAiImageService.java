package org.dromara.ai.service.service;

import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;
import org.dromara.ai.service.domain.AiImage;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.ai.api.domain.dto.query.AiImagePageQueryDTO;

/**
 * AI图片生成业务接口
 *
 * @author AI架构师
 * @since 2026-03-16
 */
public interface IAiImageService {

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
     * 分页查询图片生成记录
     *
     * @param queryDTO 查询参数
     * @return 分页结果
     */
    TableDataInfo<AiImageVO> getImagePage(AiImagePageQueryDTO queryDTO);

    /**
     * 根据ID查询图片信息
     *
     * @param id 图片ID
     * @return 图片信息
     */
    AiImageVO getImageById(Long id);

    /**
     * 删除图片记录
     *
     * @param id 图片ID
     */
    void deleteImage(Long id);

    /**
     * 批量删除图片记录
     *
     * @param ids 图片ID列表
     */
    void deleteBatchImages(java.util.List<Long> ids);
}
