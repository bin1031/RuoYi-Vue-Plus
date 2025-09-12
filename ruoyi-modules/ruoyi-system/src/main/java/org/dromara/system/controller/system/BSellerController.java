package org.dromara.system.controller.system;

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
import org.dromara.system.domain.vo.BSellerVo;
import org.dromara.system.domain.bo.BSellerBo;
import org.dromara.system.service.IBSellerService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 卖家信息
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/seller")
public class BSellerController extends BaseController {

    private final IBSellerService bSellerService;

    /**
     * 查询卖家信息列表
     */
    @SaCheckPermission("system:seller:list")
    @GetMapping("/list")
    public TableDataInfo<BSellerVo> list(BSellerBo bo, PageQuery pageQuery) {
        return bSellerService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出卖家信息列表
     */
    @SaCheckPermission("system:seller:export")
    @Log(title = "卖家信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BSellerBo bo, HttpServletResponse response) {
        List<BSellerVo> list = bSellerService.queryList(bo);
        ExcelUtil.exportExcel(list, "卖家信息", BSellerVo.class, response);
    }

    /**
     * 获取卖家信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:seller:query")
    @GetMapping("/{id}")
    public R<BSellerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(bSellerService.queryById(id));
    }

    /**
     * 新增卖家信息
     */
    @SaCheckPermission("system:seller:add")
    @Log(title = "卖家信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BSellerBo bo) {
        return toAjax(bSellerService.insertByBo(bo));
    }

    /**
     * 修改卖家信息
     */
    @SaCheckPermission("system:seller:edit")
    @Log(title = "卖家信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BSellerBo bo) {
        return toAjax(bSellerService.updateByBo(bo));
    }

    /**
     * 删除卖家信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:seller:remove")
    @Log(title = "卖家信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(bSellerService.deleteWithValidByIds(List.of(ids), true));
    }
}
