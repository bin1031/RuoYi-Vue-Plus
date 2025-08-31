package org.dromara.system.service;

import org.dromara.system.domain.vo.OrderVo;
import org.dromara.system.domain.bo.OrderBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 订单明细Service接口
 *
 * @author Lion Li
 * @date 2025-08-30
 */
public interface IOrderService {

    /**
     * 查询订单明细
     *
     * @param id 主键
     * @return 订单明细
     */
    OrderVo queryById(Long id);
    /**
     * 查询订单明细
     *
     * @param bo 主键
     * @return 订单明细
     */
    Map<String,Double> queryPageListTotelData(OrderBo bo);

    /**
     * 分页查询订单明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单明细分页列表
     */
    TableDataInfo<OrderVo> queryPageList(OrderBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的订单明细列表
     *
     * @param bo 查询条件
     * @return 订单明细列表
     */
    List<OrderVo> queryList(OrderBo bo);

    /**
     * 新增订单明细
     *
     * @param bo 订单明细
     * @return 是否新增成功
     */
    Boolean insertByBo(OrderBo bo);

    /**
     * 修改订单明细
     *
     * @param bo 订单明细
     * @return 是否修改成功
     */
    Boolean updateByBo(OrderBo bo);
    /**
     * 修改订单明细
     *
     * @param bo 订单明细
     * @return 是否修改成功
     */
    Boolean updateOrderStatus(OrderBo bo);

    /**
     * 校验并批量删除订单明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
