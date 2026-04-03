package org.dromara.system.saas.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

/**
 * 应用对象 sys_saas_application
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_saas_application")
public class SysSaasApplication extends BaseEntity {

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
