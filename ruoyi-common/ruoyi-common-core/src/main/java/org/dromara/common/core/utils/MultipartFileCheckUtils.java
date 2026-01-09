package org.dromara.common.core.utils;

import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 文件上传属性检查工具类
 * <p>
 * 功能：
 * 1. 判断类及其父类中是否包含 MultipartFile 类型的属性。
 * 2. 支持 MultipartFile 数组 (MultipartFile[]) 判断。
 * 3. 支持集合泛型判断 (如 List<MultipartFile>, Set<MultipartFile>)。
 * 4. 使用 ConcurrentHashMap 缓存反射结果，提升高频调用时的性能。
 * 5. 兼容 JDK 21 特性（如 Record，Record 的组件会被视为字段处理）。
 *
 * @author Your Name
 * @since JDK 21
 */
public class MultipartFileCheckUtils {

    /**
     * 缓存：Key 为类对象，Value 为是否包含 MultipartFile
     * 使用 ConcurrentHashMap 保证线程安全
     */
    private static final Map<Class<?>, Boolean> CACHE = new ConcurrentHashMap<>();

    /**
     * 私有构造，防止实例化
     */
    private MultipartFileCheckUtils() {
    }

    /**
     * 检查指定类是否包含 MultipartFile 属性（包含父类递归检查）
     * <p>
     * 此方法会自动使用缓存，重复调用同一 Class 时性能极高。
     *
     * @param clazz 目标类对象
     * @return true 如果包含 MultipartFile（直接、数组或集合泛型），否则 false
     */
    public static boolean containsMultipartFile(Class<?> clazz) {
        if (clazz == null) {
            return false;
        }
        // computeIfAbsent: 如果缓存中有则直接返回，没有则执行 checkClassHierarchy 并存入缓存
        return CACHE.computeIfAbsent(clazz, MultipartFileCheckUtils::checkClassHierarchy);
    }

    /**
     * 检查指定类是否包含 MultipartFile 属性（包含父类递归检查）
     * <p>
     * 可指定是否跳过缓存（通常用于开发调试或热更新场景）
     *
     * @param clazz        目标类对象
     * @param useCache     是否使用缓存
     * @return true 如果包含，否则 false
     */
    public static boolean containsMultipartFile(Class<?> clazz, boolean useCache) {
        if (clazz == null) {
            return false;
        }
        if (useCache) {
            return CACHE.computeIfAbsent(clazz, MultipartFileCheckUtils::checkClassHierarchy);
        } else {
            // 不使用缓存，直接执行检查
            return checkClassHierarchy(clazz);
        }
    }

    /**
     * 核心逻辑：递归检查类继承体系
     *
     * @param clazz 目标类
     * @return 检查结果
     */
    private static boolean checkClassHierarchy(Class<?> clazz) {
        Class<?> currentClass = clazz;
        // 循环遍历当前类及其所有父类，直到 Object 类
        while (currentClass != null && currentClass != Object.class) {
            // 检查当前类的所有声明的字段
            if (hasMultipartFileField(currentClass)) {
                return true;
            }
            // 移动到父类
            currentClass = currentClass.getSuperclass();
        }
        return false;
    }

    /**
     * 检查单个类的所有字段
     *
     * @param clazz 目标类
     * @return true 如果该类中存在符合条件的字段
     */
    private static boolean hasMultipartFileField(Class<?> clazz) {
        // 获取该类声明的所有字段（public, private, protected 等）
        // 注意：getDeclaredFields 不会包含父类字段，父类由外部循环处理
        Field[] fields = clazz.getDeclaredFields();

        // JDK 21+ 推荐使用 Stream 流式处理，代码更简洁
        return Arrays.stream(fields)
                .anyMatch(MultipartFileCheckUtils::isMultipartFileField);
    }

    /**
     * 判断单个字段是否为 MultipartFile 类型（包括数组、集合等复杂情况）
     *
     * @param field 待检查的字段
     * @return true 如果是文件上传字段
     */
    private static boolean isMultipartFileField(Field field) {
        Class<?> fieldType = field.getType();

        // 1. 基础检查：直接是 MultipartFile 类型
        if (MultipartFile.class.isAssignableFrom(fieldType)) {
            return true;
        }

        // 2. 数组检查：是否是 MultipartFile[]
        if (fieldType.isArray()) {
            Class<?> componentType = fieldType.getComponentType();
            if (MultipartFile.class.isAssignableFrom(componentType)) {
                return true;
            }
        }

        // 3. 集合/接口检查：如 List<MultipartFile>, Set<MultipartFile>, Collection<MultipartFile>
        // 注意：不直接检查 Map，因为 Spring MVC 通常用 List/Array 接收多文件
        if (Iterable.class.isAssignableFrom(fieldType) || Collection.class.isAssignableFrom(fieldType)) {
            return isGenericParameterMultipartFile(field);
        }

        return false;
    }

    /**
     * 检查集合字段的泛型参数是否为 MultipartFile
     * <p>
     * 例如：private List<MultipartFile> files;
     * 我们需要获取 List 尖括号里的类型，判断它是不是 MultipartFile
     *
     * @param field 字段
     * @return true 如果泛型类型是 MultipartFile
     */
    private static boolean isGenericParameterMultipartFile(Field field) {
        Type genericType = field.getGenericType();

        // 必须是参数化类型（即带泛型的类型，如 List<String>）
        if (genericType instanceof ParameterizedType parameterizedType) {
            // 获取实际的泛型参数数组，例如 List<String> -> [String.class]
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();

            if (actualTypeArguments.length > 0) {
                // 取第一个泛型参数（通常集合只有一个参数）
                Type firstArg = actualTypeArguments[0];

                // 处理通配符情况（虽然少见，但在反射中可能出现）
                // 这里简化处理，只判断 Class 对象
                if (firstArg instanceof Class<?> rawType) {
                    return MultipartFile.class.isAssignableFrom(rawType);
                }
            }
        }

        return false;
    }

    // ======================== 测试用例 ========================

    public static void main(String[] args) {
        System.out.println("=== 测试开始 ===");

        // 1. 测试普通对象
        System.out.println("SimpleDTO: " + containsMultipartFile(SimpleDTO.class)); // true

        // 2. 测试数组对象
        System.out.println("ArrayDTO: " + containsMultipartFile(ArrayDTO.class)); // true

        // 3. 测试集合泛型对象
        System.out.println("ListDTO: " + containsMultipartFile(ListDTO.class)); // true

        // 4. 测试不包含文件的对象
        System.out.println("NoneFileDTO: " + containsMultipartFile(NoneFileDTO.class)); // false

        // 5. 测试继承关系
        System.out.println("ChildDTO (继承自 SimpleDTO): " + containsMultipartFile(ChildDTO.class)); // true

        // 6. 性能测试（验证缓存）
        long start = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            containsMultipartFile(SimpleDTO.class);
        }
        long end = System.nanoTime();
        System.out.println("10000次调用耗时 (毫秒): " + (end - start) / 1_000_000);
    }

    // ======================== 模拟测试类 ========================

    static class SimpleDTO {
        private String name;
        private MultipartFile file; // 包含
    }

    static class ArrayDTO {
        private MultipartFile[] files; // 包含数组
    }

    static class ListDTO {
        // 包含集合泛型
        private List<MultipartFile> fileList;
        private Set<MultipartFile> fileSet;
    }

    static class NoneFileDTO {
        private String name;
        private Integer age;
    }

    static class ChildDTO extends SimpleDTO {
        private String childName;
        // 继承了父类的 file 字段，应该返回 true
    }
}
