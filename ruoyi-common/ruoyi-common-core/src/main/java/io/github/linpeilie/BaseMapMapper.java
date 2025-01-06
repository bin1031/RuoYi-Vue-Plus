package io.github.linpeilie;

import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public interface BaseMapMapper<T> {

    T convert(Map<String, Object> map);

    default T convert(Map<String, Object> map, Consumer<T> beanConsumer) {
        T bean = convert(map);
        if (Objects.nonNull(bean) && Objects.nonNull(beanConsumer)) {
            beanConsumer.accept(bean);
        }
        return bean;
    }

}
