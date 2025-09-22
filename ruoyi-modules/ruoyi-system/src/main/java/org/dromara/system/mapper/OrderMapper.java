package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.Order;
import org.dromara.system.domain.SysRole;
import org.dromara.system.domain.bo.OrderBo;
import org.dromara.system.domain.vo.OrderVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.Map;

/**
 * 订单明细Mapper接口
 *
 * @author Lion Li
 * @date 2025-08-30
 */
public interface OrderMapper extends BaseMapperPlus<Order, OrderVo> {
    Map<String, Double> queryPageListTotelData(@Param(Constants.WRAPPER) Wrapper<Order> queryWrapper);
}
