package org.dromara.common.web.context;

import cn.hutool.core.util.IdUtil;
import org.slf4j.MDC;

import java.util.Map;

/**
 * TraceId 上下文工具类（基于 MDC + ThreadLocal 双保险）
 */
public final class TraceContext {

    private static final String TRACE_ID_KEY = "traceId";

    private TraceContext() {
    }

    /**
     * 获取当前 traceId（不存在返回 null）
     */
    public static String getTraceId() {
        return MDC.get(TRACE_ID_KEY);
    }

    /**
     * 获取或创建 traceId（不存在时自动生成）
     */
    public static String getOrCreateTraceId() {
        String traceId = getTraceId();
        if (traceId == null) {
            traceId = generateTraceId();
            setTraceId(traceId);
        }
        return traceId;
    }

    /**
     * 设置 traceId 到 MDC
     */
    public static void setTraceId(String traceId) {
        if (traceId != null) {
            MDC.put(TRACE_ID_KEY, traceId);
        }
    }

    /**
     * 清理当前线程的 traceId（非常重要！）
     */
    public static void clear() {
        MDC.remove(TRACE_ID_KEY);
    }

    /**
     * 生成 traceId 的规则
     */
    public static String generateTraceId() {
        return IdUtil.getSnowflake().nextIdStr();
    }

    /**
     * 捕获当前线程的完整 MDC 上下文快照
     * <p>适用于手动创建 Thread、CompletableFuture、自定义线程池等场景</p>
     */
    public static Map<String, String> captureMdc() {
        return MDC.getCopyOfContextMap();
    }

    /**
     * 在新线程/任务中恢复完整的 MDC 上下文
     * <p>建议在新线程的开头调用，在 finally 块中调用 clear()</p>
     */
    public static void restoreMdc() {
        Map<String, String> contextMap = TraceContext.captureMdc();
        if (contextMap != null) {
            MDC.setContextMap(contextMap);
        }
    }

    /**
     * 在新线程/任务中只恢复 traceId
     */
    public static void restoreTraceId(String traceId) {
        MDC.remove(TRACE_ID_KEY);
        if (traceId != null) {
            MDC.put(TRACE_ID_KEY, traceId);
        }
    }

}
