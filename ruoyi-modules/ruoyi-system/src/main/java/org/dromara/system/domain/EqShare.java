package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 分享对象 eq_share
 *
 * @author Lion Li
 * @date 2024-07-14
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
     * 分享者用户ID
     */
    private Long shareUserId;

    /**
     * 分享者用户名称
     */
    private String shareUserName;

    /**
     * 被分享者用户ID
     */
    private Long sharedUserId;

    /**
     * 被分享者用户名称
     */
    private String sharedUserName;


}
