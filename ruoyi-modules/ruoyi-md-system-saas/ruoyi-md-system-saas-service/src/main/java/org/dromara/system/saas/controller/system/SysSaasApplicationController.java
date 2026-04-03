package org.dromara.system.saas.controller.system;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.bo.SysSaasApplicationBo;
import org.dromara.system.saas.domain.vo.SysSaasApplicationVo;
import org.dromara.system.saas.service.ISysSaasApplicationService;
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

/**
 * 应用
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/saasApplication")
public class SysSaasApplicationController extends BaseController {

    private final ISysSaasApplicationService sysSaasApplicationService;

    /**
     * 查询应用列表
     */
    @SaCheckPermission("system:saasApplication:list")
    @GetMapping("/list")
    public TableDataInfo<SysSaasApplicationVo> list(SysSaasApplicationBo bo, PageQuery pageQuery) {
        return sysSaasApplicationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应用列表
     */
    @SaCheckPermission("system:saasApplication:export")
    @Log(title = "应用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysSaasApplicationBo bo, HttpServletResponse response) {
        List<SysSaasApplicationVo> list = sysSaasApplicationService.queryList(bo);
        ExcelUtil.exportExcel(list, "应用", SysSaasApplicationVo.class, response);
    }

    /**
     * 获取应用详细信息
     *
     * @param applicationId 主键
     */
    @SaCheckPermission("system:saasApplication:query")
    @GetMapping("/{applicationId}")
    public R<SysSaasApplicationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long applicationId) {
        return R.ok(sysSaasApplicationService.queryById(applicationId));
    }

    /**
     * 新增应用
     */
    @SaCheckPermission("system:saasApplication:add")
    @Log(title = "应用", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysSaasApplicationBo bo) {
        return toAjax(sysSaasApplicationService.insertByBo(bo));
    }

    /**
     * 修改应用
     */
    @SaCheckPermission("system:saasApplication:edit")
    @Log(title = "应用", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysSaasApplicationBo bo) {
        return toAjax(sysSaasApplicationService.updateByBo(bo));
    }

    /**
     * 删除应用
     *
     * @param applicationIds 主键串
     */
    @SaCheckPermission("system:saasApplication:remove")
    @Log(title = "应用", businessType = BusinessType.DELETE)
    @DeleteMapping("/{applicationIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] applicationIds) {
        return toAjax(sysSaasApplicationService.deleteWithValidByIds(List.of(applicationIds), true));
    }
}
