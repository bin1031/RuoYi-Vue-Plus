package org.dromara.web.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.web.device.iot.DeviceMsgDto;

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
     * 设备所属用户id
     */
    private Long ownerUserId;


    /**
     * 区域名称
     */
    @ExcelProperty(value = "区域id")
    private Long areaId;

    /**
     * 区域名称
     */
    private String areaName;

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
     * 设备状态(开合度)
     * 0.已关闭
     * 10.打开10%
     * 20.打开20%
     * 30.打开30%
     * 40.打开40%
     * 50.打开50%
     * 60.打开60%
     * 70.打开70%
     * 80.打开80%
     * 90.打开90%
     * 100.打开100%
     */
    @ExcelProperty(value = "设备状态 设备的打开状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer openStatus;

    /**
     * 设备状态(开合度)
     * 0.已关闭
     * 10.打开10%
     * 20.打开20%
     * 30.打开30%
     * 40.打开40%
     * 50.打开50%
     * 60.打开60%
     * 70.打开70%
     * 80.打开80%
     * 90.打开90%
     * 100.打开100%
     * 故障状态
     */
    private String openStatusText;

    /**
     * 设备运行状态
     * 0.停止中 stop
     * 1.关闭中 closing
     * 2.开启中 opening
     * 11.红外故障 irException
     * 12.电机运转故障 motorRunException
     * 13.电机维护故障 motorMaintainException
     * 14.设备故障 deviceException
     */
    @ExcelProperty(value = "设备状态 设备的打开状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_run_status_type")
    private Integer runStatus;

    /**
     * 设备运行状态文本
     * 0.停止中 stop
     * 1.关闭中 closing
     * 2.开启中 openning
     * 11.红外故障 irException
     * 12.电机运转故障 motorRunException
     * 13.电机维护故障 motorMaintainException
     * 14.设备故障 deviceException
     */
    private String runStatusText;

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
     * 设备类型
     */
    private String equipmentType;

    /**
     * 序列号
     */
    private String serializableNum;

    /**
     * 模组版本
     */
    private String modelVersion;

    /**
     * MCU版本
     */
    private String mcuVersion;

    /**
     * wifi名称
     */
    private String wifiName;


    /**
     * 设备状态
     */
    DeviceMsgDto deviceMsgDto;



}
