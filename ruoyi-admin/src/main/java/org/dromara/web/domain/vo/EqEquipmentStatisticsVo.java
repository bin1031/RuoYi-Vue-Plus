package org.dromara.web.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 设备信息视图对象 eq_equipment_statistics
 *
 * @author zzc
 * @date 2024-08-13
 */
@Data
@ExcelIgnoreUnannotated
public class EqEquipmentStatisticsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 设备类型
     */
    @ExcelProperty(value = "设备类型")
    private Integer type;

    /**
     * 绑定设备(个)
     */
    @ExcelProperty(value = "绑定设备(个)")
    private Integer bindNum;

    /**
     * 在线设备(个)
     */
    @ExcelProperty(value = "在线设备(个)")
    private Integer onlineNum;

    /**
     * 离线设备(个)
     */
    @ExcelProperty(value = "离线设备(个)")
    private Integer offlineNum;

    /**
     * 故障设备(个)
     */
    @ExcelProperty(value = "故障设备(个)")
    private Integer faultNum;
}
