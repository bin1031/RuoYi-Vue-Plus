package org.dromara.web.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.web.domain.EqEquipment;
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
 * @author zzc
 * @date 2024-07-19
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
     * 分布id
     */
    @ExcelProperty(value = "分布id")
    private Long areaId;

    /**
     * 设备类型
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eq_equipment_type")
    private Integer type;

    /**
     * 登录账号
     */
    @ExcelProperty(value = "登录账号ID")
    private String userId;

    /**
     * 登录账号
     */
    @ExcelProperty(value = "登录账号")
    private String userName;

    /**
     * 账号昵称
     */
    @ExcelProperty(value = "账号昵称")
    private String nickName;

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
     * 开合度状态 0 10 20 30 40 50 60 70 80 90 100
     */
    @ExcelProperty(value = "设备状态", converter = ExcelDictConvert.class)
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
     * 绑定时间
     */
    @ExcelProperty(value = "绑定时间")
    private Date bindTime;

    /**
     * 操作次数
     */
    @ExcelProperty(value = "操作次数")
    private Long operationCount;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Integer orderNum;


}
