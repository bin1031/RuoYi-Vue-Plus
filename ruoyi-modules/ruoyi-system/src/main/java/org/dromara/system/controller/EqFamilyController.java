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
import org.dromara.system.domain.vo.EqFamilyVo;
import org.dromara.system.domain.bo.EqFamilyBo;
import org.dromara.system.service.IEqFamilyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 【请填写功能名称】
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/family")
public class EqFamilyController extends BaseController {

    private final IEqFamilyService eqFamilyService;

    /**
     * 查询【请填写功能名称】列表
     */
    @SaCheckPermission("system:family:list")
    @GetMapping("/list")
    public TableDataInfo<EqFamilyVo> list(EqFamilyBo bo, PageQuery pageQuery) {
        return eqFamilyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @SaCheckPermission("system:family:export")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqFamilyBo bo, HttpServletResponse response) {
        List<EqFamilyVo> list = eqFamilyService.queryList(bo);
        ExcelUtil.exportExcel(list, "【请填写功能名称】", EqFamilyVo.class, response);
    }

    /**
     * 获取【请填写功能名称】详细信息
     *
     * @param familyId 主键
     */
    @SaCheckPermission("system:family:query")
    @GetMapping("/{familyId}")
    public R<EqFamilyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long familyId) {
        return R.ok(eqFamilyService.queryById(familyId));
    }

    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:family:add")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqFamilyBo bo) {
        return toAjax(eqFamilyService.insertByBo(bo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:family:edit")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqFamilyBo bo) {
        return toAjax(eqFamilyService.updateByBo(bo));
    }

    /**
     * 删除【请填写功能名称】
     *
     * @param familyIds 主键串
     */
    @SaCheckPermission("system:family:remove")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{familyIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] familyIds) {
        return toAjax(eqFamilyService.deleteWithValidByIds(List.of(familyIds), true));
    }
}
