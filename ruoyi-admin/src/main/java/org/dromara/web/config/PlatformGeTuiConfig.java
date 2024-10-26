package org.dromara.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component(value = "platform")
@Data
@ConfigurationProperties(prefix = "platform")
public class PlatformGeTuiConfig {
    private String appId;
    private String appKey;
    private String masterSecret;
    private String packageName;
}
