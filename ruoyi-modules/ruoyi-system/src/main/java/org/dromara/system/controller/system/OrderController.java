package org.dromara.system.controller.system;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import org.dromara.system.domain.vo.OrderVo;
import org.dromara.system.domain.bo.OrderBo;
import org.dromara.system.service.IOrderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单明细
 *
 * @author Lion Li
 * @date 2025-08-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/order")
public class OrderController extends BaseController {

    private final IOrderService orderService;

    /**
     * 查询订单明细列表
     */
    @SaCheckPermission("system:order:list")
    @GetMapping("/list")
    public R<Map<String,Object>> list(OrderBo bo, PageQuery pageQuery) {
        Map<String,Object> map = new HashMap<>();
        map.put("page",orderService.queryPageList(bo, pageQuery));
        Map<String,Double> totalData=orderService.queryPageListTotelData(bo);
        map.put("totalData",totalData);
        return R.ok(map);
    }

    /**
     * 导出订单明细列表
     */
    @SaCheckPermission("system:order:export")
    @Log(title = "订单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OrderBo bo, HttpServletResponse response) {
        List<OrderVo> list = orderService.queryList(bo);
        OrderVo totalData = new OrderVo();
        totalData.setSellingPrice(new BigDecimal(0));
        totalData.setMailPrice(new BigDecimal(0));
        totalData.setActualPrice(new BigDecimal(0));
        totalData.setRevenueMoney(new BigDecimal(0));
        totalData.setSettlementAmount(new BigDecimal(0));
        totalData.setTotalPrice(new BigDecimal(0));
        totalData.setActualMailPrice(new BigDecimal(0));
        totalData.setMailRevenueMoney(new BigDecimal(0));
        totalData.setTotalRevenueMoney(new BigDecimal(0));
        for (OrderVo vo : list) {
            totalData.setSellingPrice(totalData.getSellingPrice().add(vo.getSellingPrice()));
            totalData.setMailPrice(totalData.getMailPrice().add(vo.getMailPrice()));
            totalData.setActualPrice(totalData.getActualPrice().add(vo.getActualPrice()));
            totalData.setRevenueMoney(totalData.getRevenueMoney().add(vo.getRevenueMoney()));
            totalData.setSettlementAmount(totalData.getSettlementAmount().add(vo.getSettlementAmount()));
            totalData.setTotalPrice(totalData.getTotalPrice().add(vo.getTotalPrice()));
            totalData.setActualMailPrice(totalData.getActualMailPrice().add(vo.getActualMailPrice()));
            totalData.setMailRevenueMoney(totalData.getMailRevenueMoney().add(vo.getMailRevenueMoney()));
            totalData.setTotalRevenueMoney(totalData.getTotalRevenueMoney().add(vo.getTotalRevenueMoney()));

        }
        list.add(totalData);
        ExcelUtil.exportExcel(list, "订单明细", OrderVo.class, response);
    }

    /**
     * 获取订单明细详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:order:query")
    @GetMapping("/{id}")
    public R<OrderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(orderService.queryById(id));
    }

    /**
     * 新增订单明细
     */
    @SaCheckPermission("system:order:add")
    @Log(title = "订单明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OrderBo bo) {
        return toAjax(orderService.insertByBo(bo));
    }

    /**
     * 修改订单明细
     */
    @SaCheckPermission("system:order:edit")
    @Log(title = "订单明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OrderBo bo) {
        return toAjax(orderService.updateByBo(bo));
    }  /**
     * 修改订单明细
     */
    @SaCheckPermission("system:order:edit")
    @Log(title = "订单明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/updateOrderStatus")
    public R<Void> updateOrderStatus(@Validated(EditGroup.class) @RequestBody OrderBo bo) {
        return toAjax(orderService.updateOrderStatus(bo));
    }

    /**
     * 删除订单明细
     * @param ids 主键串
     */
    @SaCheckPermission("system:order:remove")
    @Log(title = "订单明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(orderService.deleteWithValidByIds(List.of(ids), true));
    }
}
