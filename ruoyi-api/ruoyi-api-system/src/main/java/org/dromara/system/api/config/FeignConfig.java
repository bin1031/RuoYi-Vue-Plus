import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

@Configuration
public class FeignConfig {

    @Autowired
    private ClientInfoUtil clientInfoUtil;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                  // 获取客户端类型
                String clientType = clientInfoUtil.getClientType(request);

                // 获取当前系统的IP
                String currentSystemIp = clientInfoUtil.getCurrentSystemIp();

                // 将客户端信息添加到请求头
                template.header("X-Client-IP", currentSystemIp);
                template.header("X-Client-Type", clientType);
            }
        };
    }
}