package org.dromara.web.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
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
import org.dromara.web.domain.vo.EqShareVo;
import org.dromara.web.domain.bo.EqShareBo;
import org.dromara.web.service.IEqShareService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 分享
 *
 * @author zzc
 * @date 2024-07-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/device/share")
public class EqShareController extends BaseController {

    private final IEqShareService eqShareService;

    /**
     * 查询分享列表
     */
    @SaCheckPermission("device:share:list")
    @GetMapping("/list")
    public TableDataInfo<EqShareVo> list(EqShareBo bo, PageQuery pageQuery) {
        return eqShareService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出分享列表
     */
    @SaCheckPermission("device:share:export")
    @Log(title = "分享", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EqShareBo bo, HttpServletResponse response) {
        List<EqShareVo> list = eqShareService.queryList(bo);
        ExcelUtil.exportExcel(list, "分享", EqShareVo.class, response);
    }

    /**
     * 获取分享详细信息
     *
     * @param shareId 主键
     */
    @SaCheckPermission("device:share:query")
    @GetMapping("/{shareId}")
    public R<EqShareVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long shareId) {
        return R.ok(eqShareService.queryById(shareId));
    }

    /**
     * 新增分享
     */
    @SaCheckPermission("device:share:add")
    @Log(title = "分享", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EqShareBo bo) {
        if (bo.getShareUserId() == null){
            bo.setShareUserId(LoginHelper.getUserId());
            bo.setShareUserName(LoginHelper.getUsername());
        }
        return toAjax(eqShareService.insertByBo(bo));
    }

    /**
     * 修改分享
     */
    @SaCheckPermission("device:share:edit")
    @Log(title = "分享", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EqShareBo bo) {
        return toAjax(eqShareService.updateByBo(bo));
    }

    /**
     * 删除分享
     *
     * @param shareIds 主键串
     */
    @SaCheckPermission("device:share:remove")
    @Log(title = "分享", businessType = BusinessType.DELETE)
    @DeleteMapping("/{shareIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] shareIds) {
        return toAjax(eqShareService.deleteWithValidByIds(List.of(shareIds), true));
    }
}
