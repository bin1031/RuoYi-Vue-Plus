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
import org.dromara.web.domain.vo.EqEquipmentLogVo;
import org.dromara.web.domain.bo.EqEquipmentLogBo;
import org.dromara.web.service.IEqEquipmentLogService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 设备状态日志
 *
 * @author zzc
 * @date 2024-07-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/device/equipmentLog")
public class EqEquipmentLogController extends BaseController {

    private final IEqEquipmentLogService eqEquipmentLogService;

    /**
     * 查询设备状态日志列表
     */
    @SaCheckPermission("device:equipmentLog:list")
    @GetMapping("/list")
    public TableDataInfo<EqEquipmentLogVo> list(EqEquipmentLogBo bo, PageQuery pageQuery) {
        return eqEquipmentLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出设备状态日志列表
     */
    @SaCheckPermission("device:equipmentLog:export")
    @Log(title = "设备状态日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqEquipmentLogBo bo, HttpServletResponse response) {
        List<EqEquipmentLogVo> list = eqEquipmentLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "设备状态日志", EqEquipmentLogVo.class, response);
    }

    /**
     * 获取设备状态日志详细信息
     *
     * @param logId 主键
     */
    @SaCheckPermission("device:equipmentLog:query")
    @GetMapping("/{logId}")
    public R<EqEquipmentLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long logId) {
        return R.ok(eqEquipmentLogService.queryById(logId));
    }

    /**
     * 新增设备状态日志
     */
    @SaCheckPermission("device:equipmentLog:add")
    @Log(title = "设备状态日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqEquipmentLogBo bo) {
        return toAjax(eqEquipmentLogService.insertByBo(bo));
    }

    /**
     * 修改设备状态日志
     */
    @SaCheckPermission("device:equipmentLog:edit")
    @Log(title = "设备状态日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqEquipmentLogBo bo) {
        return toAjax(eqEquipmentLogService.updateByBo(bo));
    }

    /**
     * 删除设备状态日志
     *
     * @param logIds 主键串
     */
    @SaCheckPermission("device:equipmentLog:remove")
    @Log(title = "设备状态日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{logIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] logIds) {
        return toAjax(eqEquipmentLogService.deleteWithValidByIds(List.of(logIds), true));
    }
}
