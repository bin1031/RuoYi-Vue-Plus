package org.dromara.common.core.annotation;

/**
 * 租户忽略
 *
 * @author Colin
 * @date 2025/09/01
 */
public @interface TenantIgnore {

    /**
     * 是否开启忽略租户，默认为 true 开启
     * <p>
     */
    boolean enable() default true;

}
