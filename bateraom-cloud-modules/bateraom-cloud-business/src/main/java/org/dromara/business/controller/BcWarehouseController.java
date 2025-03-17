package org.dromara.business.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.business.domain.vo.BcWarehouseVo;
import org.dromara.business.domain.bo.BcWarehouseBo;
import org.dromara.business.service.IBcWarehouseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 仓库信息
 *
 * @author Lion Li
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/data/warehouse")
public class BcWarehouseController extends BaseController {

    private final IBcWarehouseService bcWarehouseService;

    /**
     * 查询仓库信息列表
     */
    @SaCheckPermission("data:warehouse:list")
    @GetMapping("/list")
    public TableDataInfo<BcWarehouseVo> list(BcWarehouseBo bo, PageQuery pageQuery) {
        return bcWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出仓库信息列表
     */
    @SaCheckPermission("data:warehouse:export")
    @Log(title = "仓库信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BcWarehouseBo bo, HttpServletResponse response) {
        List<BcWarehouseVo> list = bcWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "仓库信息", BcWarehouseVo.class, response);
    }

    /**
     * 获取仓库信息详细信息
     *
     * @param warehouseId 主键
     */
    @SaCheckPermission("data:warehouse:query")
    @GetMapping("/{warehouseId}")
    public R<BcWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long warehouseId) {
        return R.ok(bcWarehouseService.queryById(warehouseId));
    }

    /**
     * 新增仓库信息
     */
    @SaCheckPermission("data:warehouse:add")
    @Log(title = "仓库信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BcWarehouseBo bo) {
        return toAjax(bcWarehouseService.insertByBo(bo));
    }

    /**
     * 修改仓库信息
     */
    @SaCheckPermission("data:warehouse:edit")
    @Log(title = "仓库信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BcWarehouseBo bo) {
        return toAjax(bcWarehouseService.updateByBo(bo));
    }

    /**
     * 删除仓库信息
     *
     * @param warehouseIds 主键串
     */
    @SaCheckPermission("data:warehouse:remove")
    @Log(title = "仓库信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{warehouseIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] warehouseIds) {
        return toAjax(bcWarehouseService.deleteWithValidByIds(List.of(warehouseIds), true));
    }
}
