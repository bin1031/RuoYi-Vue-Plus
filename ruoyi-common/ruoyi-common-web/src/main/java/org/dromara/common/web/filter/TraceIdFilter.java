package org.dromara.common.web.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.web.context.TraceContext;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * Author: miracle
 * Date: 2026/1/14 下午1:41
 */
public class TraceIdFilter implements Filter {

    private static final String TRACE_ID_HEADER = "X-Trace-Id";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String traceId = req.getHeader(TRACE_ID_HEADER);

        // 前端传了就用前端的，没传就自己生成
        if (!StringUtils.hasText(traceId)) {
            traceId = TraceContext.generateTraceId();
        }

        try {
            TraceContext.setTraceId(traceId);
            // 可选：把 traceId 写回响应头，方便前端/测试工具看到
            resp.setHeader(TRACE_ID_HEADER, traceId);
            chain.doFilter(request, response);
        } finally {
            // 必须清理！防止线程池复用导致上下文泄漏
            TraceContext.clear();
        }
    }
}
