package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 分布管理对象 eq_area
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_area")
public class EqArea extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "area_id")
    private Long areaId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 分布位置名称
     */
    private String areaName;

    /**
     * 位置描述
     */
    private String description;


}
