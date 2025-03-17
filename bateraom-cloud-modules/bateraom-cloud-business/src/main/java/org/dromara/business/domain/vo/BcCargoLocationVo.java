package org.dromara.business.domain.vo;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.business.domain.BcCargoLocation;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * @Author zengdy
 * @Description TODO
 * @Date 2025/3/17 15:23
 * @Version 1.0
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BcCargoLocation.class)
public class BcCargoLocationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 货位ID
     */
    @ExcelProperty(value = "货位ID")
    private Long locationId;

    /**
     * 仓库ID
     */
    @ExcelProperty(value = "仓库ID")
    private Long warehouseId;

    /**
     * 货位名称
     */
    @ExcelProperty(value = "货位名称")
    private String locationName;

    /**
     * 显示顺序
     */
    @ExcelProperty(value = "显示顺序")
    private Long locationSort;

    /**
     * 状态（0正常 1停用）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
