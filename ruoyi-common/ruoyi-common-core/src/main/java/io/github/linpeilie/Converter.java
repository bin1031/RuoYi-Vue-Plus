package io.github.linpeilie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public class Converter {

    private final ConverterFactory converterFactory;

    public Converter() {
        this.converterFactory = new DefaultConverterFactory();
    }

    public Converter(final ConverterFactory converterFactory) {
        this.converterFactory = converterFactory;
    }

    public <S, T> T convert(S source, Class<T> targetType) {
        return convert(source, targetType, (Consumer<T>) null);
    }

    @SuppressWarnings("unchecked")
    public <S, T> T convert(S source, Class<T> targetType, Consumer<T> beanConsumer) {
        if (source == null) {
            return null;
        }
        BaseMapper<S, T> mapper = (BaseMapper<S, T>) converterFactory.getMapper(source.getClass(), targetType);
        if (mapper != null) {
            return mapper.convert(source, beanConsumer);
        }
        throw new ConvertException(
            "cannot find converter from " + source.getClass().getSimpleName() + " to " + targetType.getSimpleName());
    }

    public <S, T> T convert(S source, T target) {
        return convert(source, target, null);
    }

    @SuppressWarnings("unchecked")
    public <S, T> T convert(S source, T target, Consumer<T> beanConsumer) {
        if (source == null) {
            return null;
        }
        if (target == null) {
            return null;
        }
        Class<?> sourceClass = source.getClass();
        BaseMapper<S, T> mapper = (BaseMapper<S, T>) converterFactory.getMapper(sourceClass, target.getClass());
        if (mapper != null) {
            return mapper.convert(source, target, beanConsumer);
        }
        throw new ConvertException("cannot find converter from " + sourceClass.getSimpleName() + " to " +
            target.getClass().getSimpleName());
    }

    public <S, T> List<T> convert(List<S> sourceList, Class<T> targetType) {
        return convert(sourceList, targetType, (Consumer<T>) null);
    }

    @SuppressWarnings("unchecked")
    public <S, T> List<T> convert(List<S> sourceList, Class<T> targetType, Consumer<T> beanConsumer) {
        if (sourceList == null || sourceList.isEmpty()) {
            return new ArrayList<>();
        }
        Class<?> sourceType = sourceList.getFirst().getClass();
        BaseMapper<S, T> mapper = (BaseMapper<S, T>) converterFactory.getMapper(sourceType, targetType);
        if (mapper != null) {
            return mapper.convert(sourceList, beanConsumer);
        }
        throw new ConvertException("cannot find converter from " + sourceType.getSimpleName() + " to " +
            targetType.getSimpleName());
    }

    public <S, T> T convert(S source, Class<T> target, CycleAvoidingMappingContext context) {
        return convert(source, target, context, null);
    }

    @SuppressWarnings("unchecked")
    public <S, T> T convert(S source, Class<T> targetType, CycleAvoidingMappingContext context, Consumer<T> beanConsumer) {
        if (source == null) {
            return null;
        }
        BaseCycleAvoidingMapper<S, T> mapper = (BaseCycleAvoidingMapper<S, T>) converterFactory.getCycleAvoidingMapper(source.getClass(), targetType);
        if (mapper != null) {
            return mapper.convert(source, context, beanConsumer);
        }
        throw new ConvertException("cannot find converter from " + source.getClass().getSimpleName() + " to " +
            targetType.getSimpleName());
    }

    public <S, T> List<T> convert(List<S> sourceList, Class<T> targetType, CycleAvoidingMappingContext context) {
        return convert(sourceList, targetType, context, null);
    }

    @SuppressWarnings("unchecked")
    public <S, T> List<T> convert(List<S> sourceList, Class<T> targetType, CycleAvoidingMappingContext context, Consumer<T> beanConsumer) {
        if (sourceList == null || sourceList.isEmpty()) {
            return new ArrayList<>();
        }
        Class<?> sourceType = sourceList.getFirst().getClass();
        BaseCycleAvoidingMapper<S, T> mapper = (BaseCycleAvoidingMapper<S, T>) converterFactory.getCycleAvoidingMapper(sourceType, targetType);
        if (mapper != null) {
            return mapper.convert(sourceList, context, beanConsumer);
        }
        throw new ConvertException("cannot find converter from " + sourceType.getSimpleName() + " to " + targetType.getSimpleName());
    }

    public <T> T convert(Map<String, Object> map, Class<T> targetType) {
        return convert(map, targetType, (Consumer<T>) null);
    }

    public <T> T convert(Map<String, Object> map, Class<T> targetType, Consumer<T> beanConsumer) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        if (map.values().stream().allMatch(Objects::isNull)) {
            return null;
        }
        final BaseMapMapper<T> mapper = converterFactory.getMapMapper(targetType);
        if (mapper != null) {
            return mapper.convert(map, beanConsumer);
        }
        throw new ConvertException("cannot find converter from " + map.getClass().getName() + " to " +
            targetType.getSimpleName());
    }

}
