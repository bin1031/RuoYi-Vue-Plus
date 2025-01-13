package io.github.linpeilie;

import org.mapstruct.Context;
import org.mapstruct.MappingTarget;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public interface BaseCycleAvoidingMapper<S, T> extends BaseMapper<S, T> {

    T convert(S source, @Context CycleAvoidingMappingContext context);

    default T convert(S source, @Context CycleAvoidingMappingContext context, Consumer<T> beanConsumer) {
        T bean = convert(source, context);
        if (Objects.nonNull(bean) && Objects.nonNull(beanConsumer)) {
            beanConsumer.accept(bean);
        }
        return bean;
    }

    T convert(S source, @MappingTarget T target, @Context CycleAvoidingMappingContext context);

    default T convert(S source, @MappingTarget T target, @Context CycleAvoidingMappingContext context, Consumer<T> beanConsumer) {
        T bean = convert(source, target, context);
        if (Objects.nonNull(bean) && Objects.nonNull(beanConsumer)) {
            beanConsumer.accept(bean);
        }
        return bean;
    }

    default List<T> convert(List<S> sourceList, @Context CycleAvoidingMappingContext context) {
        return sourceList.stream()
            .map(item -> convert(item, context))
            .collect(Collectors.toList());
    }

    default List<T> convert(List<S> sourceList, @Context CycleAvoidingMappingContext context, Consumer<T> beanConsumer) {
        // 如果 beanConsumer 本来就为 null，则不再调用带 Consumer 参数的 convert 方法，避免在循环中进行不必要的非空判断
        if (Objects.nonNull(beanConsumer)) {
            return sourceList.stream()
                .map(source -> convert(source, context, beanConsumer))
                .collect(Collectors.toList());
        }
        return sourceList.stream()
            .map(item -> convert(item, context))
            .collect(Collectors.toList());
    }

    @Override
    default T convert(S source) {
        return convert(source, new CycleAvoidingMappingContext());
    }

    @Override
    default T convert(S source, @MappingTarget T target) {
        return convert(source, new CycleAvoidingMappingContext());
    }

    @Override
    default List<T> convert(List<S> sourceList) {
        return convert(sourceList, new CycleAvoidingMappingContext());
    }

}
