package org.dromara.common.satoken.config;

import cn.dev33.satoken.jwt.SaJwtUtil;
import jakarta.annotation.PostConstruct;
import org.dromara.common.satoken.core.CustomSaJwtTemplate;
import org.dromara.common.satoken.properties.SaTokenRsaProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 *  sa-token RSA密钥自动配置
 *
 * @author T
 */
@AutoConfiguration
@EnableConfigurationProperties(SaTokenRsaProperties.class)
@ConditionalOnProperty(value = "sa-token.rsa.enabled", havingValue = "true")
public class SaTokenRsaConfig  {
    @Autowired
    SaTokenRsaProperties properties;

    /**
     * 自定义 SaJwtUtil 生成 token 的算法
     */
    @PostConstruct
    public void setSaJwtTemplate() {
        SaJwtUtil.setSaJwtTemplate(new CustomSaJwtTemplate(properties));
    }
}
