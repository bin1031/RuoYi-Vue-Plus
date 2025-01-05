package org.dromara.web.domain.bo;

import org.dromara.web.domain.EqEquipmentLog;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 设备状态日志业务对象 eq_equipment_log
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqEquipmentLog.class, reverseConvertGenerate = false)
public class EqEquipmentLogBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long logId;

    /**
     * 用户id
     */
//    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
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
//    @NotNull(message = "设备ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentId;

    /**
     * 设备编码
     */
//    @NotBlank(message = "设备编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 状态 eq_status_log_type
     *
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
     * 101.烟雾报警 √
     * 102.红外触发报警√
     * 103.电机运行报警√
     * 104.电机维修报警√
     * 105.非APP开门提醒√
     * 106.非APP关门提醒√
     * 107.关门故障报警√
     * 108.开门故障报警√
     * 109.开门运行提醒 使用1
     * 110.关门运行提醒 使用2
     * 111.忘记关门提醒
     * 112.门体手动开启提醒√
     * 113.半开门运行提醒√
     * 114.门体停止运行提醒
     *
     * 500.设备离线 offline
     * 501.设备在线 online
     */
//    @NotNull(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer status;

    /**
     * 开合度状态 0% 10% 。。。 100%
     */
    private Integer openStatus;



    /**
     * 故障状态
     * 10.无异常 none
     * 11.红外故障 irException
     * 12.电机运转故障 motorRunException
     * 13.电机维护故障 motorMaintainException
     * 14.设备故障 deviceException
     */
    @NotNull(message = "故障状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer faultStatus;

    /**
     * 离线状态
     * 1.在线
     * 0.离线
     */
    @NotNull(message = "离线状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer lineStatus;

    /**
     * 年月日
     */
    @NotNull(message = "年月日不能为空", groups = { AddGroup.class, EditGroup.class })
    private String createdYearDay;

    /**
     * 时分秒
     */
    @NotNull(message = "时分秒不能为空", groups = { AddGroup.class, EditGroup.class })
    private String createdHourSecond;

    /**
     * 星期几
     * 0."星期日",
     * 1."星期一",
     * 2."星期二",
     * 3."星期三",
     * 4."星期四",
     * 5."星期五",
     * 6."星期六"
     */
    @NotNull(message = "星期几不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer dayOfWeek;
}
