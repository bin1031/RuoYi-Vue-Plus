package org.dromara.web.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 分享对象 eq_share
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_share")
public class EqShare extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "share_id")
    private Long shareId;

    /**
     * 分享者ID
     */
    private Long shareUserId;

    /**
     * 分享者名称
     */
    private String shareUserName;

    /**
     * 被分享者ID
     */
    private Long sharedUserId;

    /**
     * 被分享者名称
     */
    private String sharedUserName;
    /**
     * 被分享的设备IDs
     */
    private String sharedEquipmentIds;


}
