package org.dromara.common.translation.core.handler;

import cn.hutool.core.collection.CollectionUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.reflect.ReflectUtils;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.core.TranslationInterface;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 翻译集合处理器 - 默认实现
 * 用于批量翻译集合对象中添加了 {@link Translation} 注解的字段
 *
 * @author Lau
 */
@Slf4j
public class TranslationCollectionHandler {

    public Collection<Object> process(Collection<Object> value, String other) throws Exception {

        // 过滤非空对象并转为 List，保证后续操作的顺序性和可索引性
        List<Object> items = StreamUtils.filter(value, Objects::nonNull);
        if (CollectionUtil.isEmpty(items)) {
            return value;
        }

        // 获取所有需要翻译的字段及其元数据
        List<TranslationFieldInfo> fieldInfos = extractTranslationFields(items.get(0));
        if (fieldInfos.isEmpty()) {
            return items;
        }

        // 逐个字段执行批量翻译并回填
        fieldInfos.forEach(fieldInfo -> {
            try {

                // 提取原始值列表（从 source 字段获取）
                List<Object> sourceValues = extractSourceValues(items, fieldInfo.sourceField());

                // 执行批量翻译
                List<?> translatedValues = fieldInfo.translator().translation(sourceValues, fieldInfo.annotation().other());

                // 验证翻译结果数量一致性
                if (translatedValues.size() != sourceValues.size()) {
                    log.error("翻译异常，待翻译列表与翻译后列表长度不一致 - 字段：{}, 源数量：{}, 翻译数量：{}",
                        fieldInfo.targetFieldName(), sourceValues.size(), translatedValues.size());
                    return;
                }

                // 回填翻译结果到原对象（使用已缓存的 targetField，避免重复反射）
                setTranslatedValues(items, fieldInfo.targetField(), translatedValues);
            } catch (Exception e) {
                log.error("翻译失败 - fieldName: {}, type: {}",
                    fieldInfo.targetFieldName(), fieldInfo.annotation().type(), e);
            }
        });
        return items;
    }


    /**
     * 从对象中提取所有带有 {@link Translation} 注解的字段的元数据
     *
     * @param firstItem 第一个对象（用于反射分析）
     * @return 翻译字段元数据列表
     */
    private List<TranslationFieldInfo> extractTranslationFields(Object firstItem) {
        // 使用 ReflectUtils 获取所有带 @Translation 注解的字段
        Field[] translationFields = ReflectUtils.getFields(firstItem.getClass(),
                field -> field.isAnnotationPresent(Translation.class));

        if (translationFields.length == 0) {
            return Collections.emptyList();
        }

        List<TranslationFieldInfo> fieldInfos = new ArrayList<>(translationFields.length);
        for (Field field : translationFields) {
            Translation annotation = field.getAnnotation(Translation.class);
            String mapperFieldName = annotation.mapper();

            // 确定源字段名：优先使用 mapper 指定的字段，否则使用当前字段
            String sourceFieldName = mapperFieldName.isEmpty() ? field.getName() : mapperFieldName;

            // 仅处理同对象的字段名映射，优先走 Field 直取提升性能
            Field sourceField = ReflectUtils.getField(firstItem.getClass(), sourceFieldName);

            TranslationInterface<?> translator = TranslationHandler.TRANSLATION_MAPPER.get(annotation.type());
            if (translator == null) {
                continue;
            }

            // 创建字段信息记录：source 为值来源，target 为翻译结果存放位置
            fieldInfos.add(new TranslationFieldInfo(
                sourceFieldName,
                sourceField,
                field.getName(),
                field,
                annotation,
                translator
            ));
        }

        return fieldInfos;
    }


    /**
     * 从对象集合中提取指定字段的值
     *
     * @param items         对象集合
     * @param sourceField   源字段对象（若为空则不取值，直接返回全 null 列表）
     * @return 原始值列表
     */
    private List<Object> extractSourceValues(List<Object> items, Field sourceField) {
        int size = items.size();
        if (sourceField == null) {
            return new ArrayList<>(Collections.nCopies(size, null));
        }
        List<Object> values = new ArrayList<>(size);
        for (Object item : items) {
            values.add(ReflectUtils.getFieldValue(item, sourceField));
        }
        return values;
    }

    /**
     * 将翻译后的值设置回原对象集合
     * <p>
     * 直接使用已缓存的 Field 对象，避免重复反射获取
     * </p>
     *
     * @param items            对象集合
     * @param targetField      目标字段（已从 TranslationFieldInfo 中获取）
     * @param translatedValues 翻译后的值列表
     */
    private void setTranslatedValues(List<Object> items, Field targetField, List<?> translatedValues) {
        if (targetField == null) {
            return;
        }

        // 使用 fori 循环按索引回填，保证顺序一致性且避免迭代器开销
        for (int i = 0; i < items.size(); i++) {
            ReflectUtils.setFieldValue(items.get(i), targetField, translatedValues.get(i));
        }
    }

    /**
     * 翻译字段信息记录（Record 类）
     * <p>
     * 封装翻译过程中需要的字段信息，明确区分源字段（值来源）和目标字段（值存放）
     * </p>
     *
     * @param sourceFieldName 源字段名（从这里获取原始值）
     * @param sourceField     源字段对象（若 mapper 为单级属性则可复用以提升性能）
     * @param targetFieldName 目标字段名（翻译后的值存放这里）
     * @param targetField     目标字段对象（用于反射设置值）
     * @param annotation      翻译注解（包含翻译类型、mapper 等配置）
     * @param translator      翻译实现类（从 type 解析缓存）
     */
    private record TranslationFieldInfo(
        String sourceFieldName,
        Field sourceField,
        String targetFieldName,
        Field targetField,
        Translation annotation,
        TranslationInterface<?> translator
    ) {}
}
