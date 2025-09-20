package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnore;
import cn.idev.excel.annotation.format.DateTimeFormat;
import org.dromara.common.excel.annotation.ExcelRequired;
import org.dromara.common.translation.annotation.Translation;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.Order;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 订单明细视图对象 b_order
 *
 * @author Lion Li
 * @date 2025-08-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Order.class)
public class OrderVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelIgnore
    @ExcelProperty(value = "")
    private Long id;
    /**
     * 订单编号
     */
    @ExcelProperty(value = "订单编号")
    private String orderNo;
    /**
     * 宝主名称
     */
    @ExcelProperty(value = "宝主名称")
    private String baozhuName;
    /**
     * 顾客姓名
     */
    @ExcelProperty(value = "顾客姓名")
    private String customerName;

    /**
     * 顾客电话
     */
    @ExcelIgnore
    @ExcelProperty(value = "顾客电话")
    private String customerPhone;

    /**
     * 顾客id
     */
    @ExcelIgnore
    @ExcelProperty(value = "顾客id")
    private Long customerId;

    /**
     * 产品名称
     */
    @ExcelIgnore
    @ExcelProperty(value = "产品名称")
    private String productName;

    /**
     * 产品图片
     */
    @ExcelIgnore
    @ExcelProperty(value = "产品图片")
    private String productImage;

    /**
     * 产品图片Url
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "productImage")
    private String productImageUrl;
    /**
     * 销售价格
     */
    @ExcelProperty(value = "销售价格")
    private BigDecimal sellingPrice;
    /**
     * 结账金额
     */
    @ExcelProperty(value = "结账金额")
    private BigDecimal settlementAmount;
    /**
     * 收益额
     */
    @ExcelProperty(value = "收益额")
    private BigDecimal revenueMoney;

    /**
     * 邮费付款
     */
    @ExcelProperty(value = "邮费付款")
    private BigDecimal mailPrice;
    /**
     * 邮费收款
     */
    @ExcelProperty(value = "邮费收款")
    private BigDecimal actualMailPrice;
    /**
     *     邮费收益
     */
    @ExcelProperty(value = "邮费收益")
    private BigDecimal mailRevenueMoney;
    /**
     * 订单总额
     */
    @ExcelProperty(value = "订单总额")
    private BigDecimal totalPrice;

    /**
     * 实收价格
     */
    @ExcelProperty(value = "实收价格")
    private BigDecimal actualPrice;
    /**
     * 总收益
     */
    @ExcelProperty(value = "总收益")
    private BigDecimal totalRevenueMoney;
    /**
     * 退款金额
     */
    private BigDecimal refundMoney;

    /**
     * 订单状态（0未收款，1已收款，2已发货，3已签收，4已完成,5已取消，6申请退款，7申请退货，8退货已发货，9退货已签收，10退货成功）
     */
    @ExcelProperty(value = "订单状态", converter = ExcelDictConvert.class )
    @ExcelDictFormat(dictType = "order_status")
    private String orderStatus;

    /**
     * 购买日期
     */
    @ExcelProperty(value = "购买日期")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date buyData;
    /**
     * 购买时间
     */
    @ExcelProperty(value = "购买时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 支付时间
     */
    @ExcelProperty(value = "支付时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date payTime;

    /**
     * 发货时间
     */
    @ExcelProperty(value = "发货时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date shipmentTime;
    /**
     * 取消时间
     */
    @ExcelProperty(value = "取消时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date cancelTime;

    /**
     * 发货图片
     */
    @ExcelProperty(value = "发货图片")
    private String shipmentImage;

    /**
     * 发货图片Url
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "shipmentImage")
    private String shipmentImageUrl;
    /**
     * 快递单号
     */
    @ExcelProperty(value = "快递单号")
    private String trackingNumber;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 宝主id
     */
    private String baozhuId;

}
