package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 用户配置对象 eq_user_config
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eq_user_config")
public class EqUserConfig extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "config_id")
    private Long configId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 时区类型
     */
    private Integer timezoneType;

    /**
     * 时间格式
     */
    private Integer timeFormat;

    /**
     * 语言种类
     */
    private Integer languageType;


}
