package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 【请填写功能名称】对象 eq_family
 *
 * @author Lion Li
 * @date 2024-07-14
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
