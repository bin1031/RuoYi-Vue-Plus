package org.dromara.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component(value = "custom")
@Data
@ConfigurationProperties(prefix = "custom")
public class CustomGeTuiConfig {

    private String appId;
    private String appKey;
    private String masterSecret;
    private String packageName;
}
