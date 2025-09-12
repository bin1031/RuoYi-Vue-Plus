package org.dromara.system.domain.vo;

import org.dromara.system.domain.BSeller;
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
 * 卖家信息视图对象 b_seller
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BSeller.class)
public class BSellerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 卖家昵称
     */
    @ExcelProperty(value = "卖家昵称")
    private String nickName;

    /**
     * 卖家电话
     */
    @ExcelProperty(value = "卖家电话")
    private String phone;

    /**
     * 真实姓名
     */
    @ExcelProperty(value = "真实姓名")
    private String name;

    /**
     * 卖家地址
     */
    @ExcelProperty(value = "卖家地址")
    private String address;

    /**
     * 卖家备注
     */
    @ExcelProperty(value = "卖家备注")
    private String remark;


}
