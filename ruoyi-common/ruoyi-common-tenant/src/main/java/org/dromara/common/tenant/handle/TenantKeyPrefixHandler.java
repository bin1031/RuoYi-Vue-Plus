package org.dromara.common.tenant.handle;

import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.redis.handler.KeyPrefixHandler;
import org.dromara.common.tenant.helper.TenantHelper;
import org.redisson.config.NameMapper;

/**
 * 多租户redis缓存key前缀处理
 *
 * @author Lion Li
 */
@Slf4j
public class TenantKeyPrefixHandler implements NameMapper {

    /**
     * Key前缀处理器
     */
    private final KeyPrefixHandler handler;

    public TenantKeyPrefixHandler(KeyPrefixHandler handler) {
        this.handler = handler;
    }

    /**
     * 增加前缀
     */
    @Override
    public String map(String name) {
        if (StringUtils.isBlank(name)) {
            return name;
        }
        // 租户忽略和全局键检查
        if (shouldSkipTenantProcessing() || StringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return handler.map(name);
        }
        // 拼接租户前缀
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isBlank(tenantId)) {
            log.debug("无法获取有效的租户id -> Null");
            return handler.map(name);
        }
        String tenantPrefix = tenantId + ":";
        if (StringUtils.startsWith(name, tenantPrefix)) {
            // 如果存在则直接返回
            return handler.map(name);
        }
        return handler.map(tenantPrefix + name);
    }

    /**
     * 去除前缀
     */
    @Override
    public String unmap(String name) {
        String unmap = handler.unmap(name);
        if (StringUtils.isBlank(unmap)) {
            return unmap;
        }
        // 租户忽略和全局键检查
        if (shouldSkipTenantProcessing() || StringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return unmap;
        }
        // 拼接租户前缀
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isBlank(tenantId)) {
            log.debug("无法获取有效的租户id -> Null");
            return unmap;
        }
        String tenantPrefix = tenantId + ":";
        if (StringUtils.startsWith(unmap, tenantPrefix)) {
            // 如果存在则删除
            return unmap.substring(tenantPrefix.length());
        }
        return unmap;
    }

    private boolean shouldSkipTenantProcessing() {
        try {
            return InterceptorIgnoreHelper.willIgnoreTenantLine("");
        } catch (NoClassDefFoundError ignore) {
            // 有些服务不需要mp导致类不存在 忽略即可
            return false;
        }
    }

}
