package com.luban.api.controller;

import com.luban.api.entity.H5ComponentCategory;
import com.luban.api.service.H5ComponentCategoryService;
import com.luban.api.vo.H5ComponentCategoryTreeVO;
import com.luban.api.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * H5 组件分类控制器
 *
 * @author system
 * @since 2026-03-06
 */
@Tag(name = "H5 组件分类管理")
@RestController
@RequestMapping("/h5/category")
@RequiredArgsConstructor
public class H5ComponentCategoryController {

    private final H5ComponentCategoryService h5ComponentCategoryService;

    @Operation(summary = "查询所有一级分类")
    @GetMapping("/top-level")
    public Result<List<H5ComponentCategory>> getTopLevelCategories() {
        List<H5ComponentCategory> result = h5ComponentCategoryService.getTopLevelCategories();
        return new Result<>(result);
    }

    @Operation(summary = "根据父分类 ID 查询子分类")
    @GetMapping("/children")
    public Result<List<H5ComponentCategory>> getChildCategories(
            @Parameter(description = "父分类 ID", required = true) @RequestParam Long parentId) {
        
        List<H5ComponentCategory> result = h5ComponentCategoryService.getChildCategories(parentId);
        return new Result<>(result);
    }

    @Operation(summary = "根据类型查询分类")
    @GetMapping("/by-type")
    public Result<List<H5ComponentCategory>> getCategoriesByType(
            @Parameter(description = "组件类型", required = true) @RequestParam String type) {
        
        List<H5ComponentCategory> result = h5ComponentCategoryService.getCategoriesByType(type);
        return new Result<>(result);
    }

    @Operation(summary = "获取分类树形结构")
    @GetMapping("/tree")
    public Result<List<H5ComponentCategoryTreeVO>> getCategoryTree() {
        List<H5ComponentCategoryTreeVO> result = h5ComponentCategoryService.getCategoryTree();
        return new Result<>(result);
    }

    @Operation(summary = "创建分类")
    @PostMapping
    public Result<Long> create(
            @Parameter(description = "分类信息", required = true) @RequestBody @Validated H5ComponentCategory category) {
        
        Long id = h5ComponentCategoryService.create(category);
        return new Result<>(id);
    }

    @Operation(summary = "更新分类")
    @PostMapping("/update/{id}")
    public Result<Void> update(
            @Parameter(description = "分类 ID", required = true) @PathVariable Long id,
            @Parameter(description = "分类信息", required = true) @RequestBody @Validated H5ComponentCategory category) {
        
        category.setId(id);
        h5ComponentCategoryService.update(category);
        return new Result<>();
    }

    @Operation(summary = "删除分类")
    @PostMapping("/delete/{id}")
    public Result<Void> deleteById(
            @Parameter(description = "分类 ID", required = true) @PathVariable Long id) {
        h5ComponentCategoryService.deleteById(id);
        return new Result<>();
    }
}
