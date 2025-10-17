package org.dromara.common.sse.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.concurrent.TimeUnit;

/**
 * SSE 配置项
 *
 * @author Lion Li
 */
@Data
@ConfigurationProperties("sse")
public class SseProperties {

    /**
     * 是否启用 SSE 功能
     */
    private Boolean enabled;

    /**
     * 路径
     */
    private String path;

    /**
     * 心跳检测间隔，默认秒
     */
    private long heartbeatSeconds = 30;

    /**
     * 清理线程执行间隔，默认秒
     */
    private long checkIntervalSeconds = 10;

    /**
     * 时间单位（秒、分钟等），默认秒
     */
    private TimeUnit unit = TimeUnit.SECONDS;

}
