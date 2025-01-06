package org.dromara.common.core.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import io.github.linpeilie.Converter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Mapstruct 工具类
 * <p>参考文档：<a href="https://mapstruct.plus/introduction/quick-start.html">mapstruct-plus</a></p>
 *
 * @author Michelle.Chung
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MapstructUtils {

    private final static Converter CONVERTER = SpringUtils.getBean(Converter.class);

    /**
     * 将 T 类型对象，转换为 target 类型的对象并返回
     *
     * @param source     数据来源实体
     * @param targetType 目标类型 转换后的对象类型
     * @return target
     */
    public static <T, V> V convert(T source, Class<V> targetType) {
        if (ObjectUtil.hasNull(source, targetType)) {
            return null;
        }
        return CONVERTER.convert(source, targetType);
    }

    /**
     * 将 T 类型对象，转换为 target 类型的对象并返回
     *
     * @param source       数据来源实体
     * @param targetType   目标类型 转换后的对象类型
     * @param beanConsumer bean消费者 对象转换后进行一些属性设置
     * @return target
     */
    public static <T, V> V convert(T source, Class<V> targetType, Consumer<V> beanConsumer) {
        if (ObjectUtil.hasNull(source, targetType)) {
            return null;
        }
        return CONVERTER.convert(source, targetType, beanConsumer);
    }

    /**
     * 将 T 类型对象，按照配置的映射字段规则，给 target 类型的对象赋值并返回 target 对象
     *
     * @param source 数据来源实体
     * @param target 目标对象 转换后的对象
     * @return target
     */
    public static <T, V> V convert(T source, V target) {
        if (ObjectUtil.hasNull(source, target)) {
            return null;
        }
        return CONVERTER.convert(source, target);
    }

    /**
     * 将 T 类型对象，转换为 target 类型的对象并返回
     *
     * @param source       数据来源实体
     * @param target       目标对象 转换后的对象
     * @param beanConsumer bean消费者 对象转换后进行一些属性设置
     * @return target
     */
    public static <T, V> V convert(T source, V target, Consumer<V> beanConsumer) {
        if (ObjectUtil.hasNull(source, target)) {
            return null;
        }
        return CONVERTER.convert(source, target, beanConsumer);
    }

    /**
     * 将 T 类型的集合，转换为 target 类型的集合并返回
     *
     * @param sourceList 数据来源实体列表
     * @param targetType 目标类型 转换后的对象类型
     * @return targetType
     */
    public static <T, V> List<V> convert(List<T> sourceList, Class<V> targetType) {
        if (CollUtil.isEmpty(sourceList) || ObjectUtil.isNull(targetType)) {
            return CollUtil.newArrayList();
        }
        return CONVERTER.convert(sourceList, targetType);
    }

    /**
     * 将 T 类型的集合，转换为 target 类型的集合并返回
     *
     * @param sourceList   数据来源实体列表
     * @param targetType   目标类型 转换后的对象类型
     * @param beanConsumer bean消费者 对象转换后进行一些属性设置
     * @return targetType
     */
    public static <T, V> List<V> convert(List<T> sourceList, Class<V> targetType, Consumer<V> beanConsumer) {
        if (CollUtil.isEmpty(sourceList) || ObjectUtil.isNull(targetType)) {
            return CollUtil.newArrayList();
        }
        return CONVERTER.convert(sourceList, targetType, beanConsumer);
    }

    /**
     * 将 Map 转换为 beanClass 类型的集合并返回
     *
     * @param map       数据来源
     * @param beanClass bean类
     * @return bean对象
     */
    public static <T> T convert(Map<String, Object> map, Class<T> beanClass) {
        if (MapUtil.isEmpty(map) || ObjectUtil.isNull(beanClass)) {
            return null;
        }
        return CONVERTER.convert(map, beanClass);
    }

    /**
     * 将 Map 转换为 beanClass 类型的集合并返回
     *
     * @param map          数据来源
     * @param beanClass    bean类
     * @param beanConsumer bean消费者 对象转换后进行一些属性设置
     * @return bean对象
     */
    public static <T> T convert(Map<String, Object> map, Class<T> beanClass, Consumer<T> beanConsumer) {
        if (MapUtil.isEmpty(map) || ObjectUtil.isNull(beanClass)) {
            return null;
        }
        return CONVERTER.convert(map, beanClass, beanConsumer);
    }

}