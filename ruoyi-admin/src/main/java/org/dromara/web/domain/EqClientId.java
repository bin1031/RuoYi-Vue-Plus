package org.dromara.web.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 客户端与用户关联对象 eq_client_id
 *
 * @author zzc
 * @date 2024-10-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_client_id")
public class EqClientId extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 客户端id
     */
    private String cid;


}
