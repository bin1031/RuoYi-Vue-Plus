package org.dromara.common.tenant.annotation;

import java.lang.annotation.*;

/**
 * 忽略租户限制注解
 * 用于标记实体类不需要进行租户数据隔离
 * 限制: 仅允许标注在实体类上（被 mybatis-plus  @TableName 标记的类）
 * @author 金鹏
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
public @interface IgnoreTenant {
}
