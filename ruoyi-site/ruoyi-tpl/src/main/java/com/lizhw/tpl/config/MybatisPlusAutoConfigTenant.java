package com.lizhw.tpl.config;

import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.NullValue;
import net.sf.jsqlparser.expression.StringValue;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.config.MybatisPlusConfig;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.common.tenant.properties.TenantProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConditionalOnBean(MybatisPlusConfig.class)
@AutoConfiguration(after = {MybatisPlusConfig.class})
@Slf4j
public class MybatisPlusAutoConfigTenant {

    @Bean
    public TenantLineInnerInterceptor tenantLineInnerInterceptor(TenantProperties tenantProperties) {
        return new TenantLineInnerInterceptor(new TenantLineHandler() {

            @Override
            public Expression getTenantId() {
                String tenantId = LoginHelper.getTenantId();
                if (StringUtils.isBlank(tenantId)) {
                    log.error("无法获取有效的租户id -> Null");
                    return new NullValue();
                }
                // 返回固定租户
                return new StringValue(tenantId);
            }

            @Override
            public boolean ignoreTable(String tableName) {
                String tenantId = LoginHelper.getTenantId();
                // 判断是否有租户
                if (StringUtils.isNotBlank(tenantId)) {
                    // 不需要过滤租户的表
                    List<String> excludes = tenantProperties.getExcludes();
                    // 非业务表
                    List<String> tables = ListUtil.toList(
                        "gen_table",
                        "gen_table_column"
                    );
                    tables.addAll(excludes);
                    return tables.contains(tableName);
                }
                return true;
            }
        });
    }
}
