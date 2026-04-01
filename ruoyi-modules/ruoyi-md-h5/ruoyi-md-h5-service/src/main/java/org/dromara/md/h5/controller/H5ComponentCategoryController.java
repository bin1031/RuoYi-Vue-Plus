package org.dromara.md.h5.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.md.h5.api.dto.H5ComponentCategoryQueryDTO;
import org.dromara.md.h5.mapper.entity.H5ComponentCategory;
import org.dromara.md.h5.service.H5ComponentCategoryService;
import org.dromara.md.h5.api.vo.H5ComponentCategoryTreeVO;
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
@RequestMapping("category")
@RequiredArgsConstructor
public class H5ComponentCategoryController {

    private final H5ComponentCategoryService h5ComponentCategoryService;

    @Operation(summary = "分页查询分类", description = "支持查询一级分类和子分类。不传 parentId 时查询一级分类，传入 parentId 时查询对应子分类")
    @GetMapping("/page")
    public Page<H5ComponentCategory> pageCategories(
        @Parameter(description = "查询参数") @ModelAttribute H5ComponentCategoryQueryDTO queryDTO) {
        Page<H5ComponentCategory> result = h5ComponentCategoryService.pageCategories(queryDTO);
        return result;
    }

    @Operation(summary = "根据类型查询分类")
    @GetMapping("/by-type")
    public List<H5ComponentCategory> getCategoriesByType(
        @Parameter(description = "组件类型", required = true) @RequestParam String type) {

        List<H5ComponentCategory> result = h5ComponentCategoryService.getCategoriesByType(type);
        return result;
    }

    @Operation(summary = "获取分类树形结构")
    @GetMapping("/tree")
    public List<H5ComponentCategoryTreeVO> getCategoryTree() {
        List<H5ComponentCategoryTreeVO> result = h5ComponentCategoryService.getCategoryTree();
        return result;
    }

    @Operation(summary = "创建分类")
    @PostMapping
    public Long create(
        @Parameter(description = "分类信息", required = true) @RequestBody @Validated H5ComponentCategory category) {

        Long id = h5ComponentCategoryService.create(category);
        return id;
    }

    @Operation(summary = "更新分类")
    @PostMapping("/update/{id}")
    public void update(
        @Parameter(description = "分类 ID", required = true) @PathVariable Long id,
        @Parameter(description = "分类信息", required = true) @RequestBody @Validated H5ComponentCategory category) {
        category.setId(id);
        h5ComponentCategoryService.update(category);
    }

    @Operation(summary = "删除分类")
    @PostMapping("/delete/{id}")
    public void deleteById(
        @Parameter(description = "分类 ID", required = true) @PathVariable Long id) {
        h5ComponentCategoryService.deleteById(id);
    }

}
