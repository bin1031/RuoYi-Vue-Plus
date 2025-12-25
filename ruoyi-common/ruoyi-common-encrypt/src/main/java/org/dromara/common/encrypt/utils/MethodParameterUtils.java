package org.dromara.common.encrypt.utils;

import lombok.NoArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.lang.Nullable;

import java.lang.annotation.Annotation;

/**
 * 方法参数工具类
 *
 * @author 秋辞未寒
 */
@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class MethodParameterUtils {

    /**
     * 判断参数或方法上是否有指定注解
     *
     * @param parameter      参数
     * @param annotationClass 注解类
     * @return 是否有指定注解
     */
    public static <T extends Annotation> boolean hasAnnotationInParameterOrMethod(MethodParameter parameter, Class<T> annotationClass) {
        return getAnnotationInParameterOrMethod(parameter, annotationClass) != null;
    }

    /**
     * 获取参数或方法上的指定注解
     *
     * @param parameter      参数
     * @param annotationClass 注解类
     * @return 获取参数或方法上的指定注解
     */
    @Nullable
    public static <T extends Annotation> T getAnnotationInParameterOrMethod(MethodParameter parameter, Class<T> annotationClass) {
        T annotation = parameter.getParameterAnnotation(annotationClass);
        if (annotation == null) {
            annotation = parameter.getMethodAnnotation(annotationClass);
        }
        return annotation;
    }

}
