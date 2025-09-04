package org.dromara.common.satoken.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * sa-token RSA密钥配置类
 *
 * @author T
 */
@Data
@ConfigurationProperties(prefix = "sa-token.rsa")
public class SaTokenRsaProperties {

    /**
     * rsa开关
     */
    private Boolean enabled;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 私钥
     */
    private String privateKey;

}
