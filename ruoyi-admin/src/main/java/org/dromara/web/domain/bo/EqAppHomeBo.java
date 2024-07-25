package org.dromara.web.domain.bo;

import lombok.Data;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * @ClassName : EqAppHomeBo
 * @Author : ZZC
 * @Date : 2024/7/16 23:01
 * @Description :
 **/
@Data
public class EqAppHomeBo  extends BaseEntity{
    /**
     * 选取用户ID（家庭主体ID）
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
}

