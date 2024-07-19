package org.dromara.web.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 我的家庭对象 eq_family
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_family")
public class EqFamily extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 家庭id
     */
    @TableId(value = "family_id")
    private Long familyId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 家庭名称
     */
    private String familyName;


}
