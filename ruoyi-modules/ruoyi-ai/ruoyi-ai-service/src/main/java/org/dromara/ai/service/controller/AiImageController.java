package org.dromara.ai.service.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.ai.api.domain.dto.AiImageEditDTO;
import org.dromara.ai.api.domain.dto.AiImageGenerateDTO;
import org.dromara.ai.api.domain.dto.query.AiImagePageQueryDTO;
import org.dromara.ai.api.domain.vo.AiImageVO;
import org.dromara.ai.api.service.AiImageService;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI图片生成控制器
 *
 * @author AI架构师
 * @since 2026-03-16
 */
@Tag(name = "AI图片生成管理")
@RestController
@RequestMapping("/ai/image")
@RequiredArgsConstructor
public class AiImageController {

    private final AiImageService aiImageService;

    @Operation(summary = "生成图片")
    @PostMapping("/generate")
    public R<AiImageVO> generateImage(@RequestBody @Valid AiImageGenerateDTO dto) {
        AiImageVO result = aiImageService.generateImage(dto);
        return R.ok(result);
    }

    @Operation(summary = "编辑图片")
    @PostMapping("/edit")
    public R<AiImageVO> editImage(@RequestBody @Valid AiImageEditDTO dto) {
        AiImageVO result = aiImageService.editImage(dto);
        return R.ok(result);
    }

    @Operation(summary = "分页查询图片生成记录")
    @GetMapping("/page")
    public TableDataInfo<AiImageVO> getImagePage(@Valid AiImagePageQueryDTO queryDTO) {
        return aiImageService.getImagePage(queryDTO);
    }

    @Operation(summary = "根据ID查询图片信息")
    @GetMapping("/{id}")
    public R<AiImageVO> getImageById(@PathVariable Long id) {
        AiImageVO result = aiImageService.getImageById(id);
        return R.ok(result);
    }

    @Operation(summary = "删除图片记录")
    @DeleteMapping("/{id}")
    public R<Void> deleteImage(@PathVariable Long id) {
        aiImageService.deleteImage(id);
        return R.ok();
    }

    @Operation(summary = "批量删除图片记录")
    @DeleteMapping("/batch")
    public R<Void> deleteBatchImages(@RequestBody List<Long> ids) {
        aiImageService.deleteBatchImages(ids);
        return R.ok();
    }

    @Operation(summary = "获取热门图片")
    @GetMapping("/hot")
    public TableDataInfo<AiImageVO> getHotImages(
            @Parameter(description = "每页大小", required = true) @RequestParam Integer pageSize,
            @Parameter(description = "页码", required = true) @RequestParam Integer pageNum) {
        AiImagePageQueryDTO queryDTO = new AiImagePageQueryDTO();
        queryDTO.setPageNum(pageNum);
        queryDTO.setPageSize(pageSize);
        queryDTO.setStatus("SUCCESS");
        return aiImageService.getImagePage(queryDTO);
    }
}
