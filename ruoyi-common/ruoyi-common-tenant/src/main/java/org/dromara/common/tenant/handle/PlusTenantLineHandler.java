package org.dromara.common.tenant.handle;

import cn.hutool.core.annotation.AnnotationUtil;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.toolkit.SqlParserUtils;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.NullValue;
import net.sf.jsqlparser.expression.StringValue;
import org.dromara.common.core.annotation.TenantIgnore;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.common.tenant.properties.TenantProperties;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 自定义租户处理器
 *
 * @author Lion Li
 */
@Slf4j
public class PlusTenantLineHandler implements TenantLineHandler {

    private final TenantProperties tenantProperties;

    /**
     * 忽略的表
     * <p>
     * KEY：表名
     * VALUE：是否忽略
     */
    private final Map<String, Boolean> ignoreTables = new ConcurrentHashMap<>();

    public PlusTenantLineHandler(TenantProperties tenantProperties) {
        this.tenantProperties = tenantProperties;
        // 添加忽略的表
        Optional.ofNullable(tenantProperties.getExcludes()).ifPresent(tables ->
            tables.forEach(table -> addIgnoreTable(table, true)));
    }

    @Override
    public Expression getTenantId() {
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isBlank(tenantId)) {
            log.error("无法获取有效的租户id -> Null");
            return new NullValue();
        }
        // 返回固定租户
        return new StringValue(tenantId);
    }

    @Override
    public boolean ignoreTable(String tableName) {
        String tenantId = TenantHelper.getTenantId();
        // 判断是否有租户
        Boolean ignore = false;
        if (StringUtils.isNotBlank(tenantId)) {
            // 不需要过滤租户的表
            tableName = SqlParserUtils.removeWrapperSymbol(tableName);
            ignore = ignoreTables.get(tableName.toLowerCase());
            if (ignore == null) {
                ignore = computeIgnoreTable(tableName);
            }
        }
        return ignore;
    }

    private void addIgnoreTable(String tableName, boolean ignore) {
        ignoreTables.put(tableName.toLowerCase(), ignore);
    }

    private boolean computeIgnoreTable(String tableName) {
        boolean ignore;
        TableInfo tableInfo = TableInfoHelper.getTableInfo(tableName);
        if (tableInfo == null) {
            //找不到的表，说明不是项目里的或未被mp管理，不进行拦截（忽略租户）
            ignore = true;
        } else {
            // 如果添加了 @TenantIgnore 注解，看是否忽略租户
            TenantIgnore tenantIgnore = AnnotationUtil.getAnnotation(tableInfo.getEntityType(), TenantIgnore.class);
            ignore = tenantIgnore != null && tenantIgnore.enable();
        }
        // 添加到缓存
        addIgnoreTable(tableName, ignore);
        return ignore;
    }

}
