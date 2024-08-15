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
     * 用户名称
     */
    private String userName;

    /**
     * 用户昵称
     */
    private String nickName;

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
     * 状态 eq_status_log_type
     * 0.停止中 stop
     * 1.关闭中 closing
     * 2.开启中 openning
     *
     * 10.无异常 none
     * 11.红外故障 irException
     * 12.电机运转故障 motorRunException
     * 13.电机维护故障 motorMaintainException
     * 14.设备故障 deviceException
     *
     * 101.烟雾报警
     * 102.红外触发报警
     * 103.电机运行报警
     * 104.电机维修报警
     * 105.非APP开门提醒
     * 106.非APP关门提醒
     * 107.关门故障报警
     * 108.开门故障报警
     * 109.开门运行提醒
     * 110.关门运行提醒
     * 111.忘记关门提醒
     * 112.门体手动开启提醒
     * 113.半开门运行提醒
     * 114.门体停止运行提醒
     */
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer status;

    /**
     * 日志状态文本
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    private String logStatus;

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
     * 创建时间
     */
    private Date createTime;

    /**
     * 年月日时分秒
     */
    @ExcelProperty(value = "年月日时分秒")
    private String createdYearSecond;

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

