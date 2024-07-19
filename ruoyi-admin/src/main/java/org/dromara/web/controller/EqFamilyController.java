package org.dromara.web.controller;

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
import org.dromara.web.domain.vo.EqFamilyVo;
import org.dromara.web.domain.bo.EqFamilyBo;
import org.dromara.web.service.IEqFamilyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 我的家庭
 *
 * @author zzc
 * @date 2024-07-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/device/family")
public class EqFamilyController extends BaseController {

    private final IEqFamilyService eqFamilyService;

    /**
     * 查询我的家庭列表
     */
    @SaCheckPermission("device:family:list")
    @GetMapping("/list")
    public TableDataInfo<EqFamilyVo> list(EqFamilyBo bo, PageQuery pageQuery) {
        return eqFamilyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出我的家庭列表
     */
    @SaCheckPermission("device:family:export")
    @Log(title = "我的家庭", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqFamilyBo bo, HttpServletResponse response) {
        List<EqFamilyVo> list = eqFamilyService.queryList(bo);
        ExcelUtil.exportExcel(list, "我的家庭", EqFamilyVo.class, response);
    }

    /**
     * 获取我的家庭详细信息
     *
     * @param familyId 主键
     */
    @SaCheckPermission("device:family:query")
    @GetMapping("/{familyId}")
    public R<EqFamilyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long familyId) {
        return R.ok(eqFamilyService.queryById(familyId));
    }

    /**
     * 新增我的家庭
     */
    @SaCheckPermission("device:family:add")
    @Log(title = "我的家庭", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqFamilyBo bo) {
        return toAjax(eqFamilyService.insertByBo(bo));
    }

    /**
     * 修改我的家庭
     */
    @SaCheckPermission("device:family:edit")
    @Log(title = "我的家庭", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqFamilyBo bo) {
        return toAjax(eqFamilyService.updateByBo(bo));
    }

    /**
     * 删除我的家庭
     *
     * @param familyIds 主键串
     */
    @SaCheckPermission("device:family:remove")
    @Log(title = "我的家庭", businessType = BusinessType.DELETE)
    @DeleteMapping("/{familyIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] familyIds) {
        return toAjax(eqFamilyService.deleteWithValidByIds(List.of(familyIds), true));
    }
}
