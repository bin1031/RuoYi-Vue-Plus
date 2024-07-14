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
import org.dromara.system.domain.vo.EqUserConfigVo;
import org.dromara.system.domain.bo.EqUserConfigBo;
import org.dromara.system.service.IEqUserConfigService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 用户配置
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/userConfig")
public class EqUserConfigController extends BaseController {

    private final IEqUserConfigService eqUserConfigService;

    /**
     * 查询用户配置列表
     */
    @SaCheckPermission("system:userConfig:list")
    @GetMapping("/list")
    public TableDataInfo<EqUserConfigVo> list(EqUserConfigBo bo, PageQuery pageQuery) {
        return eqUserConfigService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户配置列表
     */
    @SaCheckPermission("system:userConfig:export")
    @Log(title = "用户配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqUserConfigBo bo, HttpServletResponse response) {
        List<EqUserConfigVo> list = eqUserConfigService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户配置", EqUserConfigVo.class, response);
    }

    /**
     * 获取用户配置详细信息
     *
     * @param configId 主键
     */
    @SaCheckPermission("system:userConfig:query")
    @GetMapping("/{configId}")
    public R<EqUserConfigVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long configId) {
        return R.ok(eqUserConfigService.queryById(configId));
    }

    /**
     * 新增用户配置
     */
    @SaCheckPermission("system:userConfig:add")
    @Log(title = "用户配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqUserConfigBo bo) {
        return toAjax(eqUserConfigService.insertByBo(bo));
    }

    /**
     * 修改用户配置
     */
    @SaCheckPermission("system:userConfig:edit")
    @Log(title = "用户配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqUserConfigBo bo) {
        return toAjax(eqUserConfigService.updateByBo(bo));
    }

    /**
     * 删除用户配置
     *
     * @param configIds 主键串
     */
    @SaCheckPermission("system:userConfig:remove")
    @Log(title = "用户配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{configIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] configIds) {
        return toAjax(eqUserConfigService.deleteWithValidByIds(List.of(configIds), true));
    }
}
