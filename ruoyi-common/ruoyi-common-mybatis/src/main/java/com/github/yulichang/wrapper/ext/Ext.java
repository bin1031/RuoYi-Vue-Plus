package com.github.yulichang.wrapper.ext;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.github.yulichang.wrapper.interfaces.IExt;
import org.apache.commons.lang3.ArrayUtils;
import org.dromara.common.mybatis.helper.DataBaseHelper;

import java.util.Collection;

/**
 * 扩展接口，提供基于MPJ额外的查询方法
 *
 * @author LukewarmMe
 * @since 2026/3/25
 */
public interface Ext<Children extends MPJLambdaWrapper<?>> extends IExt<Children> {

    /**
     * JSON字段属性非空查询
     * 假如 SYS_USER 中有一个数据库类型为 JSON 的字段 USER_EXT_INFO
     * 实体类中为 private UserExtInfo userExtInfo，UserExtInfo对象有属性workNumber
     * 使用方式：wrapper.jsonIsNotNull(SysUser::getUserExtInfo, UserExtInfo::getWorkNumber)
     *
     * @param jsonColumn   实体中JSON类型字段
     * @param jsonProperty JSON内部对象的属性Lambda
     */
    default <T, E> Children jsonIsNotNull(SFunction<T, ?> jsonColumn, SFunction<E, ?> jsonProperty) {
        getChildren().applyFunc(
            DataBaseHelper.buildJsonIsNotNullSql(jsonProperty),
            arg -> arg.accept(jsonColumn)
        );
        return getChildren();
    }

    /**
     * JSON字段等值查询
     * 使用方法 wrapper.jsonEqIfExists(SysUser::getUserExtInfo, UserExtInfo::getWorkNumber, userExtInfo.getWorkNumber());
     *
     * @param jsonColumn   实体类中JSON类型的字段
     * @param jsonProperty JSON内部对象的属性Lambda
     * @param jsonBean     JSON对象（传整个对象，无需get取值）
     */
    default <T, E> Children jsonEqIfExists(SFunction<T, ?> jsonColumn, SFunction<E, ?> jsonProperty, E jsonBean) {
        // 对象为空直接跳过
        if (jsonBean == null) {
            return getChildren();
        }
        Object value = jsonProperty.apply(jsonBean);
        // 值为空跳过
        if (ObjectUtil.isEmpty(value)) {
            return getChildren();
        }
        // 拼接SQL
        getChildren().applyFunc(
            DataBaseHelper.buildJsonEqSql(jsonProperty),
            arg -> arg.accept(jsonColumn),
            value
        );
        return getChildren();
    }

    /**
     * JSON字段模糊查询
     * 使用方法 wrapper.jsonLikeIfExists(SysUser::getUserExtInfo, UserExtInfo::getWorkNumber, userExtInfo.getWorkNumber());
     *
     * @param jsonColumn   实体类中JSON类型的字段
     * @param jsonProperty JSON内部对象的属性Lambda
     * @param jsonBean     JSON对象（传整个对象，无需get取值）
     */
    default <T, E> Children jsonLikeIfExists(SFunction<T, ?> jsonColumn, SFunction<E, ?> jsonProperty, E jsonBean) {
        // 对象为空直接跳过
        if (jsonBean == null) {
            return getChildren();
        }
        Object value = jsonProperty.apply(jsonBean);
        // 值为空跳过
        if (ObjectUtil.isEmpty(value)) {
            return getChildren();
        }
        // 拼接SQL
        getChildren().applyFunc(
            DataBaseHelper.buildJsonLikeSql(jsonProperty),
            arg -> arg.accept(jsonColumn),
            "%" + value.toString().trim() + "%"
        );
        return getChildren();
    }


    /**
     * 根据给定的列名和祖先值查找集合中是否存在匹配的记录
     *
     * @param column         祖级列表字段
     * @param ancestorsValue 要查询的值
     */
    default <T> Children findInSetIfExists(SFunction<T, ?> column, Object ancestorsValue) {
        // 调用getChildren()获取Children对象，并调用其findInSet方法
        // 查询条件为：ancestorsValue不为null时才进行查询
        getChildren().findInSet(ObjectUtil.isNotNull(ancestorsValue), column, ancestorsValue);
        // 返回Children对象以支持链式调用
        return getChildren();
    }

    /**
     * 根据条件执行实现 FIND_IN_SET 语句片段
     *
     * @param condition      是否执行该查询的条件
     * @param column         祖级列表字段
     * @param ancestorsValue 要查询的值
     */
    default <T> Children findInSet(boolean condition, SFunction<T, ?> column, Object ancestorsValue) {
        if (condition) {
            getChildren().findInSet(column, ancestorsValue);
        }
        return getChildren();
    }

    /**
     * 实现 FIND_IN_SET 语句片段
     * 例如：根据父部门ID查询其所有子部门的列表
     * new MPJLambdaWrapper<SysDept>()
     * .select(SysDept::getDeptId)
     * .findInSet(SysDept::getAncestors, parentId)
     *
     * @param column         祖级列表字段
     * @param ancestorsValue 要查询的值
     */
    default <T> Children findInSet(SFunction<T, ?> column, Object ancestorsValue) {
        getChildren().applyFunc(
            DataBaseHelper.findInSet(),
            arg -> arg.accept(column),
            ancestorsValue);
        return getChildren();
    }


    /**
     * 如果值存在才进行的时间范围查询
     *
     * @param timeFunc 时间查询字段
     * @param start    开始时间
     * @param end      结束时间
     */
    default <T> Children betweenIfExists(SFunction<T, ?> timeFunc, Object start, Object end) {
        if (ObjectUtil.isNotNull(start) && ObjectUtil.isNotNull(end)) {
            getChildren().between(timeFunc, start, end);
            return getChildren();
        }
        if (ObjectUtil.isNotNull(start)) {
            getChildren().ge(timeFunc, start);
            return getChildren();
        }
        if (ObjectUtil.isNotNull(end)) {
            getChildren().le(timeFunc, end);
            return getChildren();
        }
        return getChildren();
    }

    /**
     * 时间范围查询
     *
     * @param column 时间查询字段
     * @param values 时间范围
     */
    default <T> Children betweenIfExists(SFunction<T, ?> column, Object[] values) {
        Object val1 = ArrayUtils.get(values, 0);
        Object val2 = ArrayUtils.get(values, 1);
        return betweenIfExists(column, val1, val2);
    }

    /**
     * 当传入的集合不为空时才进行in查询
     *
     * @param column 查询字段
     * @param coll   集合
     */
    default <T> Children inIfExists(SFunction<T, ?> column, Collection<?> coll) {
        if (ObjectUtil.isNotEmpty(coll)) {
            getChildren().in(column, coll);
        }
        return getChildren();
    }

    /**
     * 当传入的集合不为空时才进行not in查询
     *
     * @param column 列
     * @param coll   集合
     */
    default <T> Children notInIfExists(SFunction<T, ?> column, Collection<?> coll) {
        if (ObjectUtil.isNotEmpty(coll)) {
            getChildren().notIn(column, coll);
        }
        return getChildren();
    }
}
