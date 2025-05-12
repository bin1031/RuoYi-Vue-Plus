package org.dromara.workflow.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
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
import org.dromara.workflow.domain.vo.DynamicFormDefinitionVo;
import org.dromara.workflow.domain.bo.DynamicFormDefinitionBo;
import org.dromara.workflow.service.IDynamicFormDefinitionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 表单定义
 *
 * @author Yann
 * @date 2025-05-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/formDefinition")
public class DynamicFormDefinitionController extends BaseController {

    private final IDynamicFormDefinitionService dynamicFormDefinitionService;

    /**
     * 查询表单定义列表
     */
    @SaCheckPermission("workflow:formDefinition:list")
    @GetMapping("/list")
    public TableDataInfo<DynamicFormDefinitionVo> list(DynamicFormDefinitionBo bo, PageQuery pageQuery) {
        return dynamicFormDefinitionService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取表单定义详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("workflow:formDefinition:query")
    @GetMapping("/{id}")
    public R<DynamicFormDefinitionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(dynamicFormDefinitionService.queryById(id));
    }

    /**
     * 新增表单定义
     */
    @SaCheckPermission("workflow:formDefinition:add")
    @Log(title = "表单定义", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DynamicFormDefinitionBo bo) {
        return toAjax(dynamicFormDefinitionService.insertByBo(bo));
    }

    /**
     * 修改表单定义
     */
    @SaCheckPermission("workflow:formDefinition:edit")
    @Log(title = "表单定义", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DynamicFormDefinitionBo bo) {
        return toAjax(dynamicFormDefinitionService.updateByBo(bo));
    }

    /**
     * 修改表单定义结构
     */
    @SaCheckPermission("workflow:formDefinition:edit")
    @Log(title = "表单定义", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/editFormSchema")
    public R<Void> editFormSchema(@Validated(EditGroup.class) @RequestBody DynamicFormDefinitionBo bo) {
        if (StringUtils.isBlank(bo.getFormSchema())) {
            throw new ServiceException("表单结构不能为空.");
        }
        return toAjax(dynamicFormDefinitionService.updateFormSchema(bo));
    }

    /**
     * 删除表单定义
     *
     * @param ids 主键串
     */
    @SaCheckPermission("workflow:formDefinition:remove")
    @Log(title = "表单定义", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(dynamicFormDefinitionService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 变更表单定义状态
     */
    @SaCheckPermission("workflow:formDefinition:edit")
    @Log(title = "表单定义", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody DynamicFormDefinitionBo bo) {
        if (bo.getId() == null) {
            throw new ServiceException("主键不能为空");
        }
        if (StringUtils.isBlank(bo.getStatus())) {
            throw new ServiceException("变更状态不能为空");
        }
        return toAjax(dynamicFormDefinitionService.changeStatus(bo.getId(), bo.getStatus()));
    }
}
