package org.dromara.system.controller.system;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.BSellerVo;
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
import org.dromara.system.domain.vo.BSellerSortVo;
import org.dromara.system.domain.bo.BSellerSortBo;
import org.dromara.system.service.IBSellerSortService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 上麦顺序
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/sellerSort")
public class BSellerSortController extends BaseController {

    private final IBSellerSortService bSellerSortService;

    /**
     * 查询上麦顺序列表
     */
    @SaCheckPermission("system:sellerSort:list")
    @GetMapping("/list")
    public TableDataInfo<BSellerSortVo> list(BSellerSortBo bo, PageQuery pageQuery) {
        return bSellerSortService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出上麦顺序列表
     */
    @SaCheckPermission("system:sellerSort:export")
    @Log(title = "上麦顺序", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BSellerSortBo bo, HttpServletResponse response) {
        List<BSellerSortVo> list = bSellerSortService.queryList(bo);
        ExcelUtil.exportExcel(list, "上麦顺序", BSellerSortVo.class, response);
    }

    /**
     * 获取上麦顺序详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:sellerSort:query")
    @GetMapping("/{id}")
    public R<BSellerSortVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(bSellerSortService.queryById(id));
    }
    /**
     * 获取上麦顺序详细信息
     *
     * @param payDate 上麦日期
     */
    @SaCheckPermission("system:sellerSort:query")
    @GetMapping("/queryByPayDate/{payDate}")
    public R<BSellerSortVo> queryByPayDate(@NotNull(message = "日期不能为空")
                                     @PathVariable String payDate) {
        return R.ok(bSellerSortService.queryByPayDate(payDate));
    }

    /**
     * 新增上麦顺序
     */
    @SaCheckPermission("system:sellerSort:add")
    @Log(title = "上麦顺序", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BSellerSortBo bo) {
        return toAjax(bSellerSortService.insertByBo(bo));
    }

    /**
     * 修改上麦顺序
     */
    @SaCheckPermission("system:sellerSort:edit")
    @Log(title = "上麦顺序", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BSellerSortBo bo) {
        return toAjax(bSellerSortService.updateByBo(bo));
    }

    /**
     * 删除上麦顺序
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:sellerSort:remove")
    @Log(title = "上麦顺序", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(bSellerSortService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 查询上麦顺序列表
     */
    @SaCheckPermission("system:seller:list")
    @GetMapping("/sellerList")
    public R<List<BSellerVo>>  sellerList() {
        return R.ok(bSellerSortService.querySellerList()) ;
    }
}
