package org.dromara.system.domain.bo;

import org.dromara.system.domain.Order;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.dromara.common.translation.annotation.Translation;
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
     * 顾客电话
     */
    @NotBlank(message = "顾客电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String customerPhone;

    /**
     * 顾客id
     */
    @NotNull(message = "顾客id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long customerId;

    /**
     * 产品名称
     */
    @NotBlank(message = "产品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productName;

    /**
     * 产品图片
     */
    @NotBlank(message = "产品图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productImage;

    /**
     * 销售价格
     */
    @NotNull(message = "销售价格不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sellingPrice;

    /**
     * 邮费
     */
    @NotNull(message = "邮费不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long mailPrice;

    /**
     * 实收价格
     */
    @NotNull(message = "实收价格不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long actualPrice;

    /**
     * 订单总额
     */
    @NotNull(message = "订单总额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long totalPrice;

    /**
     * 退款金额
     */
    @NotNull(message = "退款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long refundMoney;

    /**
     * 订单状态（0未收款，1已收款，2已发货，3已签收，4已完成,5已取消，6申请退款，7申请退货，8退货已发货，9退货已签收，10退货成功）
     */
    @NotBlank(message = "订单状态（0未收款，1已收款，2已发货，3已签收，4已完成,5已取消，6申请退款，7申请退货，8退货已发货，9退货已签收，10退货成功）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderStatus;

    /**
     * 购买日期
     */
    @NotBlank(message = "购买日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private String buyData;

    /**
     * 支付时间
     */
    @NotNull(message = "支付时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date payTime;

    /**
     * 发货时间
     */
    @NotNull(message = "发货时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date shipmentTime;

    /**
     * 发货图片
     */
    @NotBlank(message = "发货图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipmentImage;

    /**
     * 快递单号
     */
    @NotBlank(message = "快递单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trackingNumber;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;


}
