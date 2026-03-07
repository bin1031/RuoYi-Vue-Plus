package com.luban.api.controller;

import com.luban.api.entity.H5Tag;
import com.luban.api.service.H5TagService;
import com.luban.api.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * H5 组件标签控制器
 *
 * @author system
 * @since 2026-03-06
 */
@Tag(name = "H5 组件标签管理")
@RestController
@RequestMapping("/h5/tag")
@RequiredArgsConstructor
public class H5TagController {

    private final H5TagService h5TagService;

    @Operation(summary = "查询所有标签")
    @GetMapping
    public Result<List<H5Tag>> getAllTags() {
        List<H5Tag> result = h5TagService.getAllTags();
        return new Result<>(result);
    }

    @Operation(summary = "查询热门标签")
    @GetMapping("/hot")
    public Result<List<H5Tag>> getHotTags(
            @Parameter(description = "数量限制", required = true) @RequestParam Integer limit) {
        
        List<H5Tag> result = h5TagService.getHotTags(limit);
        return new Result<>(result);
    }

    @Operation(summary = "根据类型查询标签")
    @GetMapping("/by-type")
    public Result<List<H5Tag>> getTagsByType(
            @Parameter(description = "组件类型") @RequestParam(required = false) String type) {
        
        List<H5Tag> result = h5TagService.getTagsByType(type);
        return new Result<>(result);
    }

    @Operation(summary = "创建标签")
    @PostMapping
    public Result<Long> create(
            @Parameter(description = "标签信息", required = true) @RequestBody @Validated H5Tag tag) {
        
        Long id = h5TagService.create(tag);
        return new Result<>(id);
    }

    @Operation(summary = "更新标签")
    @PostMapping("/update/{id}")
    public Result<Void> update(
            @Parameter(description = "标签 ID", required = true) @PathVariable Long id,
            @Parameter(description = "标签信息", required = true) @RequestBody @Validated H5Tag tag) {
        
        tag.setId(id);
        h5TagService.update(tag);
        return new Result<>();
    }

    @Operation(summary = "删除标签")
    @PostMapping("/delete/{id}")
    public Result<Void> deleteById(
            @Parameter(description = "标签 ID", required = true) @PathVariable Long id) {
        h5TagService.deleteById(id);
        return new Result<>();
    }
}
