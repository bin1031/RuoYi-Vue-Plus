package org.dromara.web.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 设备信息对象 eq_user_equipment
 *
 * @author zzc
 * @date 2024-08-13
 */
@Data
public class EqUserEquipment implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 客户名称
     */
    private String nickName;

    /**
     * 绑定账号
     */
    private String userName;

    /**
     * 绑定设备(个)
     */
    @TableId(value = "bind_num")
    private Integer bindNum;

    /**
     * 在线设备(个)
     */
    private Integer onlineNum;

    /**
     * 离线设备(个)
     */
    private Integer offlineNum;


}
