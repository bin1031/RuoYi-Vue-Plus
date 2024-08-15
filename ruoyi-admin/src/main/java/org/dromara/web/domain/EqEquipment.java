package org.dromara.web.domain;

import jakarta.validation.constraints.NotNull;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 设备信息对象 eq_equipment
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_equipment")
public class EqEquipment extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "equipment_id")
    private Long equipmentId;

    /**
     * 分布id
     */
    private Long areaId;

    /**
     * 设备类型
     */
    private Integer type;

    /**
     * 设备所属用户id
     */
    private Long userId;

    /**
     * 登录账号
     */
    private String userName;

    /**
     * 账号昵称
     */
    private String nickName;

    /**
     * 设备编码
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 设备状态
     */
    private Integer status;

    /**
     * 故障状态
     */
    private Integer faultStatus;

    /**
     * 离线状态
     */
    private Integer lineStatus;

    /**
     * 绑定时间
     */
    private Date bindTime;

    /**
     * 操作次数
     */
    private Long operationCount;

    /**
     * 排序
     */
    private Integer orderNum;

}
