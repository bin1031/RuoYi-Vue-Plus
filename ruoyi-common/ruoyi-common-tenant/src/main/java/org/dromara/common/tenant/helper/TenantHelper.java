package org.dromara.common.tenant.helper;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.SpringUtils;

import java.util.Stack;
import java.util.function.Supplier;

/**
 * 租户助手
 *
 * @author Lion Li
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TenantHelper {
    private static final ThreadLocal<String> TEMP_DYNAMIC_TENANT = new ThreadLocal<>();
    private static final ThreadLocal<Stack<Integer>> REENTRANT_IGNORE = ThreadLocal.withInitial(Stack::new);


    /**
     * 开启忽略租户(开启后需手动调用 {@link #disableIgnore()} 关闭)
     */
    private static void enableIgnore() {
        Stack<Integer> reentrantStack = REENTRANT_IGNORE.get();
        if (reentrantStack.isEmpty()) {
            // 只有当栈为空时才真正开启忽略
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
        }
        reentrantStack.push(reentrantStack.size() + 1);
    }

    /**
     * 关闭忽略租户
     */
    private static void disableIgnore() {
        Stack<Integer> reentrantStack = REENTRANT_IGNORE.get();
        if (!reentrantStack.isEmpty()) {
            reentrantStack.pop(); // 出栈操作
            if (reentrantStack.isEmpty()) {
                // 当栈为空时才真正关闭忽略
                InterceptorIgnoreHelper.clearIgnoreStrategy();
            } else {
                log.info("重入忽略租户");
            }
        } else {
            log.error("关闭忽略租户失败，当前方法栈： {}", Thread.getAllStackTraces());
        }
    }

    /**
     * 在忽略租户中执行，可重入
     *
     * @param handle 处理执行方法
     */
    public static void ignore(Runnable handle) {
        enableIgnore();
        try {
            handle.run();
        } finally {
            disableIgnore();
        }
    }

    /**
     * 在忽略租户中执行，可重入
     *
     * @param handle 处理执行方法
     */
    public static <T> T ignore(Supplier<T> handle) {
        enableIgnore();
        try {
            return handle.get();
        } finally {
            disableIgnore();
        }
    }

    /**
     * 租户功能是否启用
     */
    public static boolean isEnable() {
        return Convert.toBool(SpringUtils.getProperty("tenant.enable"), false);
    }

    /**
     * 设置动态租户(一直有效 需要手动清理)
     * <p>
     * 如果为未登录状态下 那么只在当前线程内生效
     *
     * @param tenantId 租户id
     */
    private static void setDynamic(String tenantId) {
        if (!isEnable()) {
            return;
        }
        TEMP_DYNAMIC_TENANT.set(tenantId);
    }

    /**
     * 获取动态租户(一直有效 需要手动清理)
     * <p>
     * 如果为未登录状态下 那么只在当前线程内生效
     */
    private static String getDynamic() {
        if (!isEnable()) {
            return null;
        }
        return TEMP_DYNAMIC_TENANT.get();
    }

    /**
     * 清除动态租户
     */
    private static void clearDynamic() {
        if (!isEnable()) {
            return;
        }
        TEMP_DYNAMIC_TENANT.remove();
    }

    /**
     * 在动态租户中执行，不支持嵌套使用
     *
     * @param handle 处理执行方法
     */
    public static void dynamic(String tenantId, Runnable handle) {
        setDynamic(tenantId);
        try {
            handle.run();
        } finally {
            clearDynamic();
        }
    }

    /**
     * 在动态租户中执行,不支持嵌套使用，推荐在controller中使用
     *
     * @param handle 处理执行方法
     */
    public static <T> T dynamic(String tenantId, Supplier<T> handle) {
        setDynamic(tenantId);
        try {
            return handle.get();
        } finally {
            clearDynamic();
        }
    }

    /**
     * 获取id写到satoken里面
     * @return
     */
    public static Long getDynamicTenantId(Long loginTenantId) {
        String dynamic = getDynamic();
        if (StrUtil.isBlank(dynamic)) {
            log.info("获取 token 租户id: {}", loginTenantId);
            return loginTenantId;
        } else {
            log.info("获取 dynamic 租户id: {}", dynamic);
            return Long.parseLong(dynamic);
        }
    }
    /**
     * 获取id写到satoken里面
     * @return
     */
    public static String getDynamicTenantId(String loginTenantId) {
        String dynamic = getDynamic();
        if (StrUtil.isBlank(dynamic)) {
            log.info("获取 token 租户id: {}", loginTenantId);
            return loginTenantId;
        } else {
            log.info("获取 dynamic 租户id: {}", dynamic);
            return dynamic;
        }
    }
}
