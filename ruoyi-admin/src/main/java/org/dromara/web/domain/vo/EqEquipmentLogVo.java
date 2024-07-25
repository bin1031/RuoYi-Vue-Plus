package org.dromara.web.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.web.domain.EqEquipmentLog;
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
 * @author zzc
 * @date 2024-07-19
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
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

    /**
     * 设备ID
     */
    @ExcelProperty(value = "设备ID")
    private Long equipmentId;

    /**
     * 设备编码
     */
    @ExcelProperty(value = "设备编码")
    private String equipmentCode;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer status;

    /**
     * 故障状态
     */
    @ExcelProperty(value = "故障状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_fault_status")
    private Integer faultStatus;

    /**
     * 离线状态
     */
    @ExcelProperty(value = "离线状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_line_status")
    private Integer lineStatus;

    /**
     * 年月日
     */
    @ExcelProperty(value = "年月日")
    private String createdYearDay;

    /**
     * 时分秒
     */
    @ExcelProperty(value = "时分秒")
    private String createdHourSecond;

    /**
     * 星期几
     */
    @ExcelProperty(value = "星期几", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_week_type")
    private Integer dayOfWeek;


}
