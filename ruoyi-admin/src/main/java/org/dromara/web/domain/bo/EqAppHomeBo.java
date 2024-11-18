package org.dromara.web.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * @ClassName : EqAppHomeBo
 * @Author : ZZC
 * @Date : 2024/7/16 23:01
 * @Description :
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class EqAppHomeBo  extends BaseEntity{
    /**
     * 选取用户ID（家庭主体ID） 当前登录用户非家庭主体用户时，该字段必传
     */
    private Long userId;
    /**
     * 分布ID
     */
    private Long areaId;
    /**
     * 设备ID
     */
    private Long equipmentId;
    /**
     * 设备编码
     */
    private String equipmentCode;
    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 密码（密码校验时使用）
     */
    private String password;

    /**
     * 时区zoneId 用于日志 （传入字典eq_timezone_type 中的remark值 如：UTC+08:00）
     */
    private String zoneId;

    /**
     * 排序
     */
    private Integer orderNum;
}

