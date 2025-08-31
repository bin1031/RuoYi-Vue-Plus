package org.dromara.system.domain.bo;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.system.domain.Order;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.dromara.common.translation.annotation.Translation;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;

/**
 * 订单明细业务对象 b_order
 *
 * @author Lion Li
 * @date 2025-08-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Order.class, reverseConvertGenerate = false)
public class OrderBo extends BaseEntity {

    /**
     *
     */
    private Long id;

    /**
     * 顾客姓名
     */
    @NotBlank(message = "顾客姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String customerName;
    /**
     * 订单编号
     */
    private String orderNo;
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
    @NotBlank(message = "产品图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productImage;
    /**
     * 结账金额
     */
    private BigDecimal settlementAmount;
    /**
     * 销售价格
     */
    @NotNull(message = "销售价格不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sellingPrice;

    /**
     * 邮费
     */
    private BigDecimal mailPrice;

    /**
     * 实收价格
     */
    private BigDecimal actualPrice;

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
     * 订单总额
     */
    private BigDecimal totalPrice;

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
    @NotBlank(message = "购买日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private String buyData;

    /**
     * 支付时间
     */
    private Date payTime;

    /**
     * 发货时间
     */
    private Date shipmentTime;
    /**
     * 收益额
     */
    private BigDecimal revenueMoney;
    /**
     * 发货图片
     */
    private String shipmentImage;

    /**
     * 快递单号
     */
    private String trackingNumber;
    /**
     * 宝主名称
     */

    private String baozhuName;
    /**
     * 宝主id
     */
    private String baozhuId;

    /**
     * 备注
     */
    private String remark;
    /**
     * 取消时间
     */
    private Date cancelTime;

}
