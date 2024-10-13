package org.dromara.system.saas.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应用对象 sys_saas_application
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_saas_application")
public class Sys2Application extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "application_id")
    private Long applicationId;

    /**
     * 应用名称
     */
    private String applicationName;

    /**
     * 应用code
     */
    private String applicationCode;


}
