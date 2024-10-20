package org.dromara.web.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 设备信息视图对象 eq_user_equipment
 *
 * @author zzc
 * @date 2024-08-13
 */
@Data
@ExcelIgnoreUnannotated
public class EqUserEquipmentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 用户名称
     */
    @ExcelProperty(value = "用户名称")
    private String userId;

    /**
     * 客户名称
     */
    @ExcelProperty(value = "客户名称")
    private String nickName;

    /**
     * 绑定账号
     */
    @ExcelProperty(value = "绑定账号")
    private String userName;

    /**
     * 帐号状态（0正常 1停用）
     */
    @ExcelProperty(value = "账号状态")
    private String status;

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


}
