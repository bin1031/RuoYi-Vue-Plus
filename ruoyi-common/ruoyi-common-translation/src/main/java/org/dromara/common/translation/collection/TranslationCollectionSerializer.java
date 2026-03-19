package org.dromara.common.translation.collection;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ClassUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.reflect.AnnotationUtils;
import org.dromara.common.translation.core.handler.TranslationCollectionHandler;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

import java.util.Collection;

/**
 * 集合翻译序列化器
 *
 * @author 秋辞未寒
 */
@Slf4j
public class TranslationCollectionSerializer extends ValueSerializer<TranslationCollectionWrapper<?>> {

    private static final TranslationCollectionHandler TRANSLATION_HANDLER = new TranslationCollectionHandler();
    @Override
    public void serialize(TranslationCollectionWrapper<?> value, JsonGenerator gen, SerializationContext provider) throws JacksonException {
        if (CollUtil.isEmpty(value)) {
            return;
        }
        Class<?> elementType = value.getElementType();
        if (elementType == null) {
            elementType = ClassUtil.getClass(CollUtil.getFirst(value));
        }
        // 获取包装原内容（很重要！！！！！！如果原样使用的话，会无限递归！）
        Collection<?> collection = value.getCollection();
        TranslationCollection annotation = AnnotationUtils.getAnnotation(elementType, TranslationCollection.class);
        if (annotation != null ) {
            try {
                collection = TRANSLATION_HANDLER.process((Collection<Object>) collection, annotation.other());
            } catch (Exception e) {
                log.error("翻译处理异常，value: {}", value, e);
                // 出现异常时输出原始值而不是中断序列化
                collection = value.getCollection();
            }

        }
        gen.writeStartArray();
        for (Object o : collection) {
            gen.writePOJO(o);
        }
        gen.writeEndArray();
    }

}
