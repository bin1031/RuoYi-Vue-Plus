package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.BSellerSort;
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
 * 上麦顺序视图对象 b_seller_sort
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BSellerSort.class)
public class BSellerSortVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 卖家id
     */
    @ExcelProperty(value = "卖家id")
    private Long sellerId;

    /**
     * 上麦时间
     */
    @ExcelProperty(value = "上麦时间")
    private Date payDate;

    /**
     * 顺序
     */
    @ExcelProperty(value = "顺序")
    private Long sort;


}
