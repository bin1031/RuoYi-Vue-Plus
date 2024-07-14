package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.EqEquipment;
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
 * 设备信息视图对象 eq_equipment
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqEquipment.class)
public class EqEquipmentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long equipmentId;

    /**
     * 设备类型(0 卷帘门)
     */
    @ExcelProperty(value = "设备类型(0 卷帘门)", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_equipment_type")
    private Integer type;

    /**
     * 绑定账号，即登录账号
     */
    @ExcelProperty(value = "绑定账号，即登录账号")
    private String userName;

    /**
     * 绑定人，即登录账号昵称
     */
    @ExcelProperty(value = "绑定人，即登录账号昵称")
    private String nickName;

    /**
     * 设备编码，唯一
     */
    @ExcelProperty(value = "设备编码，唯一")
    private String equipmentCode;

    /**
     * 设备状态（1:开门停止 2:关门停止 3:开门故障停止 4:关门故障停止 5:开门故障反弹 6:关门故障反弹 ）
     */
    @ExcelProperty(value = "设备状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_status_type")
    private Integer status;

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
     * 操作次数
     */
    @ExcelProperty(value = "操作次数")
    private Long operationCount;


}
