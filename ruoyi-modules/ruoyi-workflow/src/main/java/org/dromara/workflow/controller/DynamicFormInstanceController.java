package org.dromara.workflow.controller;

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
import org.dromara.workflow.domain.vo.DynamicFormInstanceVo;
import org.dromara.workflow.domain.bo.DynamicFormInstanceBo;
import org.dromara.workflow.service.IDynamicFormInstanceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 表单实例
 *
 * @author Yann
 * @date 2025-05-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/formInstance")
public class DynamicFormInstanceController extends BaseController {

    private final IDynamicFormInstanceService dynamicFormInstanceService;

    /**
     * 查询表单实例列表
     */
    @SaCheckPermission("workflow:formInstance:list")
    @GetMapping("/list")
    public TableDataInfo<DynamicFormInstanceVo> list(DynamicFormInstanceBo bo, PageQuery pageQuery) {
        return dynamicFormInstanceService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出表单实例列表
     */
    @SaCheckPermission("workflow:formInstance:export")
    @Log(title = "表单实例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DynamicFormInstanceBo bo, HttpServletResponse response) {
        List<DynamicFormInstanceVo> list = dynamicFormInstanceService.queryList(bo);
        ExcelUtil.exportExcel(list, "表单实例", DynamicFormInstanceVo.class, response);
    }

    /**
     * 获取表单实例详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("workflow:formInstance:query")
    @GetMapping("/{id}")
    public R<DynamicFormInstanceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(dynamicFormInstanceService.queryById(id));
    }

    /**
     * 新增表单实例
     */
    @SaCheckPermission("workflow:formInstance:add")
    @Log(title = "表单实例", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<DynamicFormInstanceVo> add(@Validated(AddGroup.class) @RequestBody DynamicFormInstanceBo bo) {
        return R.ok(dynamicFormInstanceService.insertByBo(bo));
    }

    /**
     * 修改表单实例
     */
    @SaCheckPermission("workflow:formInstance:edit")
    @Log(title = "表单实例", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<DynamicFormInstanceVo> edit(@Validated(EditGroup.class) @RequestBody DynamicFormInstanceBo bo) {
        return R.ok(dynamicFormInstanceService.updateByBo(bo));
    }

    /**
     * 删除表单实例
     *
     * @param ids 主键串
     */
    @SaCheckPermission("workflow:formInstance:remove")
    @Log(title = "表单实例", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(dynamicFormInstanceService.deleteWithValidByIds(List.of(ids), true));
    }
}
