package org.dromara.web.controller.app;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.validate.SaveGroup;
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
import org.dromara.web.domain.vo.EqClientIdVo;
import org.dromara.web.domain.bo.EqClientIdBo;
import org.dromara.web.service.IEqClientIdService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 客户端与用户关联
 *
 * @author zzc
 * @date 2024-10-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dromara/clientId")
public class EqClientIdController extends BaseController {

    private final IEqClientIdService eqClientIdService;

    /**
     * 查询客户端与用户关联列表
     */
    @GetMapping("/list")
    public TableDataInfo<EqClientIdVo> list(EqClientIdBo bo, PageQuery pageQuery) {
        return eqClientIdService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出客户端与用户关联列表
     */
    @Log(title = "客户端与用户关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqClientIdBo bo, HttpServletResponse response) {
        List<EqClientIdVo> list = eqClientIdService.queryList(bo);
        ExcelUtil.exportExcel(list, "客户端与用户关联", EqClientIdVo.class, response);
    }

    /**
     * 获取客户端与用户关联详细信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    public R<EqClientIdVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(eqClientIdService.queryById(id));
    }

    /**
     * 保存客户端与用户关联
     */
    @Log(title = "客户端与用户关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("save")
    public R<Void> saveBo(@Validated(SaveGroup.class) @RequestBody EqClientIdBo bo) {
        return toAjax(eqClientIdService.saveBo(bo));
    }

    /**
     * 新增客户端与用户关联
     */
    @Log(title = "客户端与用户关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqClientIdBo bo) {
        return toAjax(eqClientIdService.insertByBo(bo));
    }

    /**
     * 修改客户端与用户关联
     */
    @Log(title = "客户端与用户关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqClientIdBo bo) {
        return toAjax(eqClientIdService.updateByBo(bo));
    }

    /**
     * 删除客户端与用户关联
     *
     * @param ids 主键串
     */
    @Log(title = "客户端与用户关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(eqClientIdService.deleteWithValidByIds(List.of(ids), true));
    }
}
