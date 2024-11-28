package org.dromara.common.mybatis.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.springframework.util.ObjectUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Optional;

/**
 * 参数处理
 *
 * @author zjmm
 */
public class QueryUtil {

    /**
     * 等价于 =，例: eq("name", "老王") ---> name = '老王'
     */
    public final static String q_eq = "=";

    /**
     * 等价于 <>，例: ne("name", "老王") ---> name <> '老王'
     */
    public final static String q_ne = "<>";

    /**
     * 等价于 >，例: gt("name", "老王") ---> name > '老王'
     */
    public final static String q_gt = ">";

    /**
     * 等价于 >=，例: ge("name", "老王") ---> name >= '老王'
     */
    public final static String q_ge = ">=";

    /**
     * 等价于 <，例: lt("name", "老王") ---> name < '老王'
     */
    public final static String q_lt = "<";

    /**
     * 等价于 <=，例: le("name", "老王") ---> name <= '老王'
     */
    public final static String q_le = "<=";

    /**
     * 等价于 =，例: eq("name", "老王") ---> name = '老王'
     */
    public final static String eq = "eq";

    /**
     * 等价于 <>，例: ne("name", "老王") ---> name <> '老王'
     */
    public final static String ne = "ne";

    /**
     * 等价于 >，例: gt("name", "老王") ---> name > '老王'
     */
    public final static String gt = "gt";

    /**
     * 等价于 >=，例: ge("name", "老王") ---> name >= '老王'
     */
    public final static String ge = "ge";

    /**
     * 等价于 <，例: lt("name", "老王") ---> name < '老王'
     */
    public final static String lt = "lt";

    /**
     * 等价于 <=，例: le("name", "老王") ---> name <= '老王'
     */
    public final static String le = "le";

    /**
     * 等价于 between a and b, 例： between("age", 18, 30) ---> age between 18 and 30
     */
    public final static String between = "between";

    /**
     * 等价于 not between a and b, 例： notBetween("age", 18, 30) ---> age not between 18 and 30
     */
    public final static String notBetween = "notBetween";

    /**
     * 等价于 字段 IN (v0, v1, ...),例: in("age",{1,2,3}) ---> age in (1,2,3)
     */
    public final static String in = "in";

    /**
     * 等价于 字段 NOT IN (v0, v1, ...), 例: notIn("age",{1,2,3}) ---> age not in (1,2,3)
     */
    public final static String notIn = "notIn";

    /**
     * 等价于 字段 IN (sql 语句), 例: inSql("id", "select id from table where id < 3") ---> id in (select id from table where id < 3)
     */
    public final static String inSql = "inSql";
    /**
     * 等价于 字段 NOT IN (sql 语句)
     */
    public final static String notInSql = "notInSql";

    /**
     * 等价于 LIKE '%值%'，例: like("name", "王") ---> name like '%王%'
     */
    public final static String like = "like";

    /**
     * 等价于 NOT LIKE '%值%'，例: notLike("name", "王") ---> name not like '%王%'
     */
    public final static String notLike = "notLike";

    /**
     * 等价于 LIKE '%值'，例: likeLeft("name", "王") ---> name like '%王'
     */
    public final static String likeLeft = "likeLeft";

    /**
     * 等价于 LIKE '值%'，例: likeRight("name", "王") ---> name like '王%'
     */
    public final static String likeRight = "likeRight";

    /**
     * 等价于 IS NULL，例: isNull("name") ---> name is null
     */
    public final static String isNull = "isNull";

    /**
     * 等价于 IS NOT NULL，例: isNotNull("name") ---> name is not null
     */
    public final static String isNotNull = "isNotNull";

    public final static String asc = "asc";
    public final static String desc = "desc";

    public static <T, M> QueryWrapper<T> toWrapper(QueryWrapper<T> wrapper, M m) {
        Class<?> aClass = m.getClass();
        Field[] declaredFields = aClass.getDeclaredFields();

        for (Field field : declaredFields) {
            //判断field是否被static修饰
            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            field.setAccessible(true);
            //获取字段名
            QueryCriteria annotation = field.getAnnotation(QueryCriteria.class);
            String name = StrUtil.toUnderlineCase(Optional.ofNullable(annotation)
                    .map(QueryCriteria::name)
                    .filter(StrUtil::isNotBlank)
                    .orElseGet(field::getName));

            //获取排序方式
            String order = Optional.ofNullable(annotation).map(QueryCriteria::order).orElse("");

            if (asc.equalsIgnoreCase(order)) {
                wrapper.orderByAsc(name);
            }
            if (desc.equalsIgnoreCase(order)) {
                wrapper.orderByDesc(name);
            }

            if (Optional.ofNullable(annotation).map(QueryCriteria::exit).orElse(false)) {
                continue;
            }

            //获取比较方式
            String criteria = Optional.ofNullable(annotation).map(QueryCriteria::criteria).orElse(QueryUtil.eq);

            Object value = getValue(m, field);
            if (ObjectUtils.isEmpty(value)) {
                if (Optional.ofNullable(annotation).map(QueryCriteria::required).orElse(false)) {
                    throw new ServiceException(name + "参数内容必填");
                } else {
                    continue;
                }
            }
            //添加条件
            addWrapper(wrapper, name, criteria, value);
        }

        return wrapper;
    }

    private static <M> Object getValue(M m, Field field) {
        try {
            return field.get(m);
        } catch (IllegalAccessException e) {
            return null;
        }
    }

    /**
     * 有查询条件调用
     *
     * @param m qo对象
     * @return wrapper
     */
    public static <T, M> QueryWrapper<T> toWrapper(M m) {
        if (m == null) {
            return new QueryWrapper<T>();
        }
        return toWrapper(new QueryWrapper<T>(), m);
    }

    /**
     * 无查询条件调用
     */
    public static <T> QueryWrapper<T> newWrapper() {
        return new QueryWrapper<T>();
    }

    private static <T> void addWrapper(QueryWrapper<T> wrapper, String name, String criteria, Object value) {
        switch (criteria) {
            case q_eq, eq -> wrapper.eq(name, value);
            case q_ne, ne -> wrapper.ne(name, value);
            case q_gt, gt -> wrapper.gt(name, value);
            case q_ge, ge -> wrapper.ge(name, value);
            case q_lt, lt -> wrapper.lt(name, value);
            case q_le, le -> wrapper.le(name, value);
            case between -> {
                if (value instanceof List<?> list) {
                    if (list.size() >= 2) {
                        wrapper.between(name, list.get(0), list.get(1));
                        break;
                    }
                } else if (value instanceof Object[] arr) {
                    if (arr.length >= 2) {
                        wrapper.between(name, arr[0], arr[1]);
                        break;
                    }
                }
                throw new ServiceException(name + "字段传值请用list");
            }
            case notBetween -> {
                if (value instanceof List<?> list) {
                    if (list.size() >= 2) {
                        wrapper.notBetween(name, list.get(0), list.get(1));
                        break;
                    }
                } else if (value instanceof Object[] arr) {
                    if (arr.length >= 2) {
                        wrapper.notBetween(name, arr[0], arr[1]);
                        break;
                    }
                }
                throw new ServiceException(name + "字段传值请用list");
            }
            case in -> {
                if (value instanceof List<?> list) {
                    Object[] array = list.toArray();
                    wrapper.in(name, array);
                } else {
                    wrapper.in(name, value);
                }
            }
            case notIn -> wrapper.notIn(name, value);
            case inSql -> wrapper.inSql(name, value.toString());
            case notInSql -> wrapper.notInSql(name, value.toString());
            case like -> wrapper.like(name, value);
            case notLike -> wrapper.notLike(name, value);
            case likeLeft -> wrapper.likeLeft(name, value);
            case likeRight -> wrapper.likeRight(name, value);
            case isNull -> wrapper.isNull(name);
            case isNotNull -> wrapper.isNotNull(name);
        }
    }


}
