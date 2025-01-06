package io.github.linpeilie;

import io.github.linpeilie.utils.CollectionUtils;
import org.mapstruct.MappingTarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public interface BaseMapper<S, T> {

    T convert(S source);

    default T convert(S source, Consumer<T> beanConsumer) {
        T bean = convert(source);
        if (Objects.nonNull(bean) && Objects.nonNull(beanConsumer)) {
            beanConsumer.accept(bean);
        }
        return bean;
    }

    T convert(S source, @MappingTarget T target);

    default T convert(S source, @MappingTarget T target, Consumer<T> beanConsumer) {
        T bean = convert(source, target);
        if (Objects.nonNull(bean) && Objects.nonNull(beanConsumer)) {
            beanConsumer.accept(bean);
        }
        return bean;
    }

    default List<T> convert(List<S> sourceList) {
        return convert(sourceList, null);
    }

    default List<T> convert(List<S> sourceList, Consumer<T> beanConsumer) {
        if (CollectionUtils.isEmpty(sourceList)) {
            return new ArrayList<>();
        }
        // 如果 beanConsumer 本来就为 null，则不再调用带 Consumer 参数的 convert 方法，避免在循环中进行不必要的非空判断
        if (Objects.nonNull(beanConsumer)) {
            return sourceList.stream()
                .map(source -> convert(source, beanConsumer))
                .collect(Collectors.toList());
        }
        return sourceList.stream()
            .map(this::convert)
            .collect(Collectors.toList());
    }

}
