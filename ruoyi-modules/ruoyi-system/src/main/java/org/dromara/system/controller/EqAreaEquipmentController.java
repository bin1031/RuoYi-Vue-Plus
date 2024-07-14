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
import org.dromara.system.domain.vo.EqAreaEquipmentVo;
import org.dromara.system.domain.bo.EqAreaEquipmentBo;
import org.dromara.system.service.IEqAreaEquipmentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 用户分布设备关联
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/areaEquipment")
public class EqAreaEquipmentController extends BaseController {

    private final IEqAreaEquipmentService eqAreaEquipmentService;

    /**
     * 查询用户分布设备关联列表
     */
    @SaCheckPermission("system:areaEquipment:list")
    @GetMapping("/list")
    public TableDataInfo<EqAreaEquipmentVo> list(EqAreaEquipmentBo bo, PageQuery pageQuery) {
        return eqAreaEquipmentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户分布设备关联列表
     */
    @SaCheckPermission("system:areaEquipment:export")
    @Log(title = "用户分布设备关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqAreaEquipmentBo bo, HttpServletResponse response) {
        List<EqAreaEquipmentVo> list = eqAreaEquipmentService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户分布设备关联", EqAreaEquipmentVo.class, response);
    }

    /**
     * 获取用户分布设备关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:areaEquipment:query")
    @GetMapping("/{id}")
    public R<EqAreaEquipmentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(eqAreaEquipmentService.queryById(id));
    }

    /**
     * 新增用户分布设备关联
     */
    @SaCheckPermission("system:areaEquipment:add")
    @Log(title = "用户分布设备关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqAreaEquipmentBo bo) {
        return toAjax(eqAreaEquipmentService.insertByBo(bo));
    }

    /**
     * 修改用户分布设备关联
     */
    @SaCheckPermission("system:areaEquipment:edit")
    @Log(title = "用户分布设备关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqAreaEquipmentBo bo) {
        return toAjax(eqAreaEquipmentService.updateByBo(bo));
    }

    /**
     * 删除用户分布设备关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:areaEquipment:remove")
    @Log(title = "用户分布设备关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(eqAreaEquipmentService.deleteWithValidByIds(List.of(ids), true));
    }
}
