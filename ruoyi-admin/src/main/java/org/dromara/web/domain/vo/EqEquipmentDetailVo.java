package org.dromara.web.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.web.device.iot.DeviceMsgDto;
import org.dromara.web.domain.EqEquipment;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 设备信息视图对象 eq_equipment
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
public class EqEquipmentDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long equipmentId;

    /**
     * 设备编码
     */
    @ExcelProperty(value = "设备编码")
    private String equipmentCode;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String equipmentName;

    /**
     * 设备状态
     */
    @ExcelProperty(value = "设备状态 设备的打开状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer status;

    /**
     * 设备状态
     */
    @ExcelProperty(value = "设备状态 设备的打开状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_run_status_type")
    private Integer runStatus;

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
     * 绑定时间
     */
    @ExcelProperty(value = "绑定时间")
    private Date bindTime;

    /**
     * 设备状态
     */
    DeviceMsgDto deviceMsgDto;



}
