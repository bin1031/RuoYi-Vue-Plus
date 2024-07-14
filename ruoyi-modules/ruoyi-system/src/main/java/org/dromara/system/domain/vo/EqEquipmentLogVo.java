package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.EqEquipmentLog;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 设备状态日志视图对象 eq_equipment_log
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqEquipmentLog.class)
public class EqEquipmentLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long logId;

    /**
     * 设备ID
     */
    @ExcelProperty(value = "设备ID")
    private Long equipmentId;

    /**
     * 创建时间（年月日时分秒）
     */
    @ExcelProperty(value = "创建时间", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "年=月日时分秒")
    private Date createdDatetime;

    /**
     * 创建年月日
     */
    @ExcelProperty(value = "创建年月日")
    private Date createdYearDay;

    /**
     * 创建时分秒
     */
    @ExcelProperty(value = "创建时分秒")
    private Date createdHourSecond;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer status;

    /**
     * 星期几
     */
    @ExcelProperty(value = "星期几", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_week_type")
    private Integer dayOfWeek;


}
