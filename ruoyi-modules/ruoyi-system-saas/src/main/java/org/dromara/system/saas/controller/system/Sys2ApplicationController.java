package org.dromara.system.saas.controller.system;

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
import org.dromara.system.saas.domain.vo.Sys2ApplicationVo;
import org.dromara.system.saas.domain.bo.Sys2ApplicationBo;
import org.dromara.system.saas.service.ISys2ApplicationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应用
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system2/application")
public class Sys2ApplicationController extends BaseController {

    private final ISys2ApplicationService sysApplicationService;

    /**
     * 查询应用列表
     */
    @SaCheckPermission("system:application:list")
    @GetMapping("/list")
    public TableDataInfo<Sys2ApplicationVo> list(Sys2ApplicationBo bo, PageQuery pageQuery) {
        return sysApplicationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应用列表
     */
    @SaCheckPermission("system:application:export")
    @Log(title = "应用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(Sys2ApplicationBo bo, HttpServletResponse response) {
        List<Sys2ApplicationVo> list = sysApplicationService.queryList(bo);
        ExcelUtil.exportExcel(list, "应用", Sys2ApplicationVo.class, response);
    }

    /**
     * 获取应用详细信息
     *
     * @param applicationId 主键
     */
    @SaCheckPermission("system:application:query")
    @GetMapping("/{applicationId}")
    public R<Sys2ApplicationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long applicationId) {
        return R.ok(sysApplicationService.queryById(applicationId));
    }

    /**
     * 新增应用
     */
    @SaCheckPermission("system:application:add")
    @Log(title = "应用", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody Sys2ApplicationBo bo) {
        return toAjax(sysApplicationService.insertByBo(bo));
    }

    /**
     * 修改应用
     */
    @SaCheckPermission("system:application:edit")
    @Log(title = "应用", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody Sys2ApplicationBo bo) {
        return toAjax(sysApplicationService.updateByBo(bo));
    }

    /**
     * 删除应用
     *
     * @param applicationIds 主键串
     */
    @SaCheckPermission("system:application:remove")
    @Log(title = "应用", businessType = BusinessType.DELETE)
    @DeleteMapping("/{applicationIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] applicationIds) {
        return toAjax(sysApplicationService.deleteWithValidByIds(List.of(applicationIds), true));
    }
}
