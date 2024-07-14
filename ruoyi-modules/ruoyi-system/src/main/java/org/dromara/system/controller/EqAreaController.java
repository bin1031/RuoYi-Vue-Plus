package org.dromara.system.controller;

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
import org.dromara.system.domain.vo.EqAreaVo;
import org.dromara.system.domain.bo.EqAreaBo;
import org.dromara.system.service.IEqAreaService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 分布管理
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/area")
public class EqAreaController extends BaseController {

    private final IEqAreaService eqAreaService;

    /**
     * 查询分布管理列表
     */
    @SaCheckPermission("system:area:list")
    @GetMapping("/list")
    public TableDataInfo<EqAreaVo> list(EqAreaBo bo, PageQuery pageQuery) {
        return eqAreaService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出分布管理列表
     */
    @SaCheckPermission("system:area:export")
    @Log(title = "分布管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqAreaBo bo, HttpServletResponse response) {
        List<EqAreaVo> list = eqAreaService.queryList(bo);
        ExcelUtil.exportExcel(list, "分布管理", EqAreaVo.class, response);
    }

    /**
     * 获取分布管理详细信息
     *
     * @param areaId 主键
     */
    @SaCheckPermission("system:area:query")
    @GetMapping("/{areaId}")
    public R<EqAreaVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long areaId) {
        return R.ok(eqAreaService.queryById(areaId));
    }

    /**
     * 新增分布管理
     */
    @SaCheckPermission("system:area:add")
    @Log(title = "分布管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqAreaBo bo) {
        return toAjax(eqAreaService.insertByBo(bo));
    }

    /**
     * 修改分布管理
     */
    @SaCheckPermission("system:area:edit")
    @Log(title = "分布管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqAreaBo bo) {
        return toAjax(eqAreaService.updateByBo(bo));
    }

    /**
     * 删除分布管理
     *
     * @param areaIds 主键串
     */
    @SaCheckPermission("system:area:remove")
    @Log(title = "分布管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{areaIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] areaIds) {
        return toAjax(eqAreaService.deleteWithValidByIds(List.of(areaIds), true));
    }
}
