package org.dromara.business.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.business.domain.bo.BcCargoLocationBo;
import org.dromara.business.domain.vo.BcCargoLocationVo;
import org.dromara.business.service.IBcCargoLocationService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author zengdy
 * @Description TODO
 * @Date 2025/3/17 15:30
 * @Version 1.0
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/data/cargoLocation")
public class BcCargoLocationController extends BaseController {

    private final IBcCargoLocationService bcCargoLocationService;

    /**
     * 查询货位信息列表
     */
    @SaCheckPermission("data:cargoLocation:list")
    @GetMapping("/list")
    public TableDataInfo<BcCargoLocationVo> list(BcCargoLocationBo bo, PageQuery pageQuery) {
        return bcCargoLocationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出货位信息列表
     */
    @SaCheckPermission("data:cargoLocation:export")
    @Log(title = "货位信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BcCargoLocationBo bo, HttpServletResponse response) {
        List<BcCargoLocationVo> list = bcCargoLocationService.queryList(bo);
        ExcelUtil.exportExcel(list, "货位信息", BcCargoLocationVo.class, response);
    }

    /**
     * 获取货位信息详细信息
     *
     * @param locationId 主键
     */
    @SaCheckPermission("data:cargoLocation:query")
    @GetMapping("/{locationId}")
    public R<BcCargoLocationVo> getInfo(@NotNull(message = "主键不能为空")
                                        @PathVariable Long locationId) {
        return R.ok(bcCargoLocationService.queryById(locationId));
    }

    /**
     * 新增货位信息
     */
    @SaCheckPermission("data:cargoLocation:add")
    @Log(title = "货位信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BcCargoLocationBo bo) {
        return toAjax(bcCargoLocationService.insertByBo(bo));
    }

    /**
     * 修改货位信息
     */
    @SaCheckPermission("data:cargoLocation:edit")
    @Log(title = "货位信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BcCargoLocationBo bo) {
        return toAjax(bcCargoLocationService.updateByBo(bo));
    }

    /**
     * 删除货位信息
     *
     * @param locationIds 主键串
     */
    @SaCheckPermission("data:cargoLocation:remove")
    @Log(title = "货位信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{locationIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] locationIds) {
        return toAjax(bcCargoLocationService.deleteWithValidByIds(List.of(locationIds), true));
    }
}
