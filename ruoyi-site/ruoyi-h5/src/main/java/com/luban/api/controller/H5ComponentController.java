
package com.luban.api.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.luban.api.entity.H5Component;
import com.luban.api.service.H5ComponentService;
import com.luban.api.vo.H5ComponentVO;
import com.luban.api.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * H5 组件控制器
 *
 * @author system
 * @since 2026-03-06
 */
@Tag(name = "H5 组件管理")
@RestController
@RequestMapping("/h5/component")
@RequiredArgsConstructor
public class H5ComponentController {

    private final H5ComponentService h5ComponentService;

    @Operation(summary = "根据 ID 查询组件")
    @GetMapping("/{id}")
    public Result<H5ComponentVO> getById(
            @Parameter(description = "组件 ID") @PathVariable Long id) {
        H5ComponentVO vo = h5ComponentService.getById(id);
        return new Result<>(vo);
    }

    @Operation(summary = "分页查询组件列表")
    @GetMapping("/page")
    public Result<Page<H5ComponentVO>> getPage(
            @Parameter(description = "页码", required = true) @RequestParam Integer page,
            @Parameter(description = "每页大小", required = true) @RequestParam Integer pageSize,
            @Parameter(description = "组件类型") @RequestParam(required = false) String type,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword,
            @Parameter(description = "分类 ID") @RequestParam(required = false) Long categoryId,
            @Parameter(description = "标签 ID") @RequestParam(required = false) Long tagId) {
        
        Page<H5ComponentVO> result = h5ComponentService.getPage(page, pageSize, type, keyword, categoryId, tagId);
        return new Result<>(result);
    }

    @Operation(summary = "创建组件")
    @PostMapping
    public Result<Long> create(
            @Parameter(description = "组件信息", required = true) @RequestBody @Validated H5Component component,
            @Parameter(description = "分类 ID 列表") @RequestBody(required = false) List<Long> categoryIds,
            @Parameter(description = "标签 ID 列表") @RequestBody(required = false) List<Long> tagIds) {
        
        Long id = h5ComponentService.create(component, categoryIds, tagIds);
        return new Result<>(id);
    }

    @Operation(summary = "更新组件")
    @PostMapping("/update/{id}")
    public Result<Void> update(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id,
            @Parameter(description = "组件信息", required = true) @RequestBody @Validated H5Component component,
            @Parameter(description = "分类 ID 列表") @RequestBody(required = false) List<Long> categoryIds,
            @Parameter(description = "标签 ID 列表") @RequestBody(required = false) List<Long> tagIds) {
        
        component.setId(id);
        h5ComponentService.update(component, categoryIds, tagIds);
        return new Result<>();
    }

    @Operation(summary = "删除组件")
    @PostMapping("/delete/{id}")
    public Result<Void> deleteById(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.deleteById(id);
        return new Result<>();
    }

    @Operation(summary = "批量删除组件")
    @PostMapping("/batch")
    public Result<Void> deleteBatch(
            @Parameter(description = "组件 ID 列表", required = true) @RequestBody List<Long> ids) {
        h5ComponentService.deleteBatch(ids);
        return new Result<>();
    }

    @Operation(summary = "增加使用次数")
    @PostMapping("/{id}/usage")
    public Result<Void> incrementUsageCount(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.incrementUsageCount(id);
        return new Result<>();
    }

    @Operation(summary = "增加点赞数")
    @PostMapping("/{id}/like")
    public Result<Void> incrementLikeCount(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.incrementLikeCount(id);
        return new Result<>();
    }

    @Operation(summary = "获取热门组件")
    @GetMapping("/hot")
    public Result<List<H5ComponentVO>> getHotComponents(
            @Parameter(description = "组件类型") @RequestParam(required = false) String type,
            @Parameter(description = "数量限制", required = true) @RequestParam Integer limit) {
        
        List<H5ComponentVO> result = h5ComponentService.getHotComponents(type, limit);
        return new Result<>(result);
    }
}
