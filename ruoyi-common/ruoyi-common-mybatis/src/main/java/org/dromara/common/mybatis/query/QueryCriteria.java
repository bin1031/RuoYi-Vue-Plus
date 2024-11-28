package org.dromara.common.mybatis.query;

import java.lang.annotation.*;

/**
 * 查询条件
 *  修饰查询类qo
 *
 */
@Target(value = {ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface QueryCriteria {
    /**
     * 条件， 例：QueryUtil.eq
     */
    String criteria() default QueryUtil.eq;

    /**
     * 字段， 默认为字段名 多表联查可通过 @QueryCriteria(name = "table.fieldName")配置具有别名的字段
     */
    String name() default "";

    /**
     * 跳过当前字段
     */
    boolean exit() default false;

    /**
     * 是否必填
     */
    boolean required() default false;

    /**
     * 排序方式
     * eq: QueryUtil.asc  or QueryUtil.desc
     */
    String order() default "";

}
