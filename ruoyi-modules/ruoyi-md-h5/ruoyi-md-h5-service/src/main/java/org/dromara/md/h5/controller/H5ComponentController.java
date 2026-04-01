
package org.dromara.md.h5.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.md.h5.api.dto.H5ComponentDTO;
import org.dromara.md.h5.api.dto.query.H5ComponentPageQueryDTO;
import org.dromara.md.h5.service.H5ComponentService;
import org.dromara.md.h5.api.vo.H5ComponentVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * H5 组件控制器
 *
 * @author system
 * @since 2026-03-06
 */
@Tag(name = "H5 组件管理")
@RestController
@RequestMapping("component")
@RequiredArgsConstructor
public class H5ComponentController {

    private final H5ComponentService h5ComponentService;

    @Operation(summary = "根据 ID 查询组件")
    @GetMapping("/{id}")
    public H5ComponentVO getById(
            @Parameter(description = "组件 ID") @PathVariable Long id) {
        return h5ComponentService.getById(id);
    }

    @Operation(summary = "分页查询组件列表")
    @GetMapping("/page")
    public Page<H5ComponentVO> getPage(@Valid H5ComponentPageQueryDTO queryDTO) {
        return h5ComponentService.getPage(queryDTO);
    }

    @Operation(summary = "查询指定分类下排行前几的组件")
    @GetMapping("/top")
    public Map<Long, List<H5ComponentVO>> getPageByTopComponents(
            @Parameter(description = "每页大小", required = true) @RequestParam Integer pageSize,
            @Parameter(description = "分类 IDS", required = true) @RequestParam List<Long> categoryIds) {
        return h5ComponentService.getPageByTopComponents(pageSize, categoryIds);
    }

    @Operation(summary = "创建组件")
    @PostMapping
    public Long create(
            @Parameter(description = "组件信息", required = true) @RequestBody @Valid H5ComponentDTO dto) {

        return h5ComponentService.create(dto);
    }

    @Operation(summary = "更新组件")
    @PostMapping("/update/{id}")
    public void update(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id,
            @Parameter(description = "组件信息", required = true) @RequestBody @Valid H5ComponentDTO dto) {

        dto.setId(id);
        h5ComponentService.update(dto);
    }

    @Operation(summary = "删除组件")
    @PostMapping("/delete/{id}")
    public void deleteById(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.deleteById(id);
    }

    @Operation(summary = "批量删除组件")
    @PostMapping("/batch")
    public void deleteBatch(
            @Parameter(description = "组件 ID 列表", required = true) @RequestBody List<Long> ids) {
        h5ComponentService.deleteBatch(ids);
    }

    @Operation(summary = "增加使用次数")
    @PostMapping("/{id}/usage")
    public void incrementUsageCount(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.incrementUsageCount(id);
    }

    @Operation(summary = "增加点赞数")
    @PostMapping("/{id}/like")
    public void incrementLikeCount(
            @Parameter(description = "组件 ID", required = true) @PathVariable Long id) {
        h5ComponentService.incrementLikeCount(id);
    }

    @Operation(summary = "获取热门组件")
    @GetMapping("/hot")
    public List<H5ComponentVO> getHotComponents(
            @Parameter(description = "组件类型") @RequestParam(required = false) String type,
            @Parameter(description = "数量限制", required = true) @RequestParam Integer limit) {

        return h5ComponentService.getHotComponents(type, limit);
    }
}
