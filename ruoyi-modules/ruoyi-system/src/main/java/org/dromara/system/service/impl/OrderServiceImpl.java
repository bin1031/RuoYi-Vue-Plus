package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.redis.utils.RedisUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.OrderBo;
import org.dromara.system.domain.vo.OrderVo;
import org.dromara.system.domain.Order;
import org.dromara.system.mapper.OrderMapper;
import org.dromara.system.service.IOrderService;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 订单明细Service业务层处理
 *
 * @author Lion Li
 * @date 2025-08-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements IOrderService {

    private final OrderMapper baseMapper;

    /**
     * 查询订单明细
     *
     * @param id 主键
     * @return 订单明细
     */
    @Override
    public OrderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    @Override
    public Map<String, Double> queryPageListTotelData(OrderBo bo) {
        LambdaQueryWrapper<Order> lqw = buildQueryWrapper(bo);
        lqw.eq( Order::getDelFlag, "0");
        return baseMapper.queryPageListTotelData(lqw);
    }

    /**
     * 分页查询订单明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单明细分页列表
     */
    @Override
    public TableDataInfo<OrderVo> queryPageList(OrderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Order> lqw = buildQueryWrapper(bo);
        Page<OrderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单明细列表
     *
     * @param bo 查询条件
     * @return 订单明细列表
     */
    @Override
    public List<OrderVo> queryList(OrderBo bo) {
        LambdaQueryWrapper<Order> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Order> buildQueryWrapper(OrderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Order> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(Order::getCreateTime);
        lqw.like(StringUtils.isNotBlank(bo.getCustomerName()), Order::getCustomerName, bo.getCustomerName());
        lqw.like(StringUtils.isNotBlank(bo.getBaozhuName()), Order::getBaozhuName, bo.getBaozhuName());
        lqw.like(StringUtils.isNotBlank(bo.getOrderNo()), Order::getOrderNo, bo.getOrderNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCustomerPhone()), Order::getCustomerPhone, bo.getCustomerPhone());
        lqw.eq(bo.getCustomerId() != null, Order::getCustomerId, bo.getCustomerId());
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), Order::getProductName, bo.getProductName());
        lqw.eq(StringUtils.isNotBlank(bo.getProductImage()), Order::getProductImage, bo.getProductImage());
        lqw.eq(bo.getSellingPrice() != null, Order::getSellingPrice, bo.getSellingPrice());
        lqw.eq(bo.getMailPrice() != null, Order::getMailPrice, bo.getMailPrice());
        lqw.eq(bo.getActualPrice() != null, Order::getActualPrice, bo.getActualPrice());
        lqw.eq(bo.getTotalPrice() != null, Order::getTotalPrice, bo.getTotalPrice());
        lqw.eq(bo.getRefundMoney() != null, Order::getRefundMoney, bo.getRefundMoney());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderStatus()), Order::getOrderStatus, bo.getOrderStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getBuyData()), Order::getBuyData, bo.getBuyData());
        lqw.eq(bo.getPayTime() != null, Order::getPayTime, bo.getPayTime());
        lqw.eq(bo.getShipmentTime() != null, Order::getShipmentTime, bo.getShipmentTime());
        lqw.eq(StringUtils.isNotBlank(bo.getShipmentImage()), Order::getShipmentImage, bo.getShipmentImage());
        lqw.eq(StringUtils.isNotBlank(bo.getTrackingNumber()), Order::getTrackingNumber, bo.getTrackingNumber());
        if(bo.getParams() != null){
            if(bo.getParams().get("buyDataBeginTime")!=null && !"".equals(bo.getParams().get("buyDataBeginTime"))){
                lqw.between(Order::getBuyData,bo.getParams().get("buyDataBeginTime"),bo.getParams().get("buyDataEndTime"));
            }
            if(bo.getParams().get("payTimeBeginTime")!=null && !"".equals(bo.getParams().get("payTimeEndTime"))){
                lqw.between(Order::getBuyData,bo.getParams().get("payTimeBeginTime"),bo.getParams().get("payTimeEndTime"));
            }
            if(bo.getParams().get("shipmentTimeBeginTime")!=null && !"".equals(bo.getParams().get("shipmentTimeEndTime"))){
                lqw.between(Order::getBuyData,bo.getParams().get("shipmentTimeBeginTime"),bo.getParams().get("shipmentTimeEndTime"));
            }
        }
        return lqw;
    }

    /**
     * 新增订单明细
     *
     * @param bo 订单明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OrderBo bo) {
        Order add = MapstructUtils.convert(bo, Order.class);
        validEntityBeforeSave(add);
        if (add != null) {
            add.setActualPrice(add.getSellingPrice().add(add.getActualMailPrice()));
            add.setOrderNo(getOrderNo());
            add.setSettlementAmount(add.getSellingPrice().multiply(new BigDecimal("0.9")));
            add.setRevenueMoney(add.getSellingPrice().subtract(add.getSettlementAmount()));
            add.setTotalPrice(add.getSellingPrice().add(add.getActualMailPrice()));
            add.setMailRevenueMoney(add.getActualMailPrice().subtract(add.getMailPrice()));
            add.setTotalRevenueMoney(add.getRevenueMoney().add(add.getMailRevenueMoney()));
            add.setRefundMoney(new BigDecimal("0.00"));
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单明细
     *
     * @param bo 订单明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OrderBo bo) {
        Order update = MapstructUtils.convert(bo, Order.class);
        validEntityBeforeSave(update);
        if (update != null) {
            update.setActualPrice(update.getSellingPrice().add(update.getActualMailPrice()));
            update.setSettlementAmount(update.getSellingPrice().multiply(new BigDecimal("0.9")));
            update.setRevenueMoney(update.getSellingPrice().subtract(update.getSettlementAmount()));
            update.setTotalPrice(update.getSellingPrice().add(update.getActualMailPrice()));
            update.setMailRevenueMoney(update.getActualMailPrice().subtract(update.getMailPrice()));
            update.setTotalRevenueMoney(update.getRevenueMoney().add(update.getMailRevenueMoney()));
        }
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean updateOrderStatus(OrderBo bo) {
        UpdateWrapper<Order> orderUpdateWrapper = new UpdateWrapper<Order>();
        orderUpdateWrapper.eq("id", bo.getId());
        orderUpdateWrapper.set("order_status",bo.getOrderStatus());
              if(bo.getOrderStatus().equals("1")){
                  orderUpdateWrapper.set("pay_time",DateUtils.getNowDate());
              }
              if(bo.getOrderStatus().equals("0")){
                  orderUpdateWrapper.set("pay_time",null);
              }
              if(bo.getOrderStatus().equals("6")){
                  orderUpdateWrapper.set("cancel_time",DateUtils.getNowDate());
              }else{
                  orderUpdateWrapper.set("cancel_time",null);
              }
          return baseMapper.update(orderUpdateWrapper) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Order entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    public  String getOrderNo() {
        long orderNoDes=0;
        if(!RedisUtils.hasKey("orderNo")){
            RedisUtils.setAtomicValue("orderNo",0);
            orderNoDes= RedisUtils.incrAtomicValue("orderNo");
            // 获取当前日期和时间
            LocalDateTime now = LocalDateTime.now();
            // 获取当天的结束时间（23:59:59）
            LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

            // 计算剩余时间
            Duration remainingDuration = Duration.between(now, endOfDay);
            long remainingMillis = remainingDuration.toMillis();
            RedisUtils.expire("orderNo",Duration.ofMillis(remainingMillis));
        }else{
            orderNoDes=RedisUtils.incrAtomicValue("orderNo");
        }
        return "DJ"+DateUtils.getCurrentDate()+String.format("%04d",orderNoDes);
    }
}
