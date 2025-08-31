package org.dromara.system.domain;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.translation.annotation.Translation;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;

/**
 * 订单明细对象 b_order
 *
 * @author Lion Li
 * @date 2025-08-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("b_order")
public class Order extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 顾客姓名
     */
    private String customerName;

    /**
     * 顾客电话
     */
    private String customerPhone;

    /**
     * 顾客id
     */
    private Long customerId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 产品图片
     */
    private String productImage;

    /**
     * 销售价格
     */
    private BigDecimal sellingPrice;

    /**
     * 邮费实收
     */
    private BigDecimal actualMailPrice;
    /**
     *     邮费收益
     */
    private BigDecimal mailRevenueMoney;
    /**
     * 总收益
     */
    private BigDecimal totalRevenueMoney;
    /**
     * 收益额
     */
    private BigDecimal revenueMoney;

    /**
     * 邮费
     */
    private BigDecimal mailPrice;

    /**
     * 实收价格
     */
    private BigDecimal actualPrice;

    /**
     * 订单总额
     */
    private BigDecimal totalPrice;
    /**
     * 结账金额
     */
    private BigDecimal settlementAmount;
    /**
     * 退款金额
     */
    private BigDecimal refundMoney;

    /**
     * 订单状态（0未收款，1已收款，2已发货，3已签收，4已完成,5已取消，6申请退款，7申请退货，8退货已发货，9退货已签收，10退货成功）
     */
    private String orderStatus;

    /**
     * 购买日期
     */
    private String buyData;

    /**
     * 支付时间
     */
    private Date payTime;
    /**
     * 取消时间
     */
    private Date cancelTime;

    /**
     * 发货时间
     */
    private Date shipmentTime;

    /**
     * 发货图片
     */
    private String shipmentImage;

    /**
     * 快递单号
     */
    private String trackingNumber;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;

    /**
     * 备注
     */
    private String remark;
    /**
     * 宝主名称
     */

    private String baozhuName;
    /**
     * 宝主id
     */
    private String baozhuId;

}
