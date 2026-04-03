package org.dromara.h5;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 鲁班H5 api启动类
 *
 * @author WeiHongBin
 */
@EnableDubbo(scanBasePackages = {"org.dromara.system.saas.dubbo"})
@SpringBootApplication(scanBasePackages = {"org.dromara"})
public class MallH5Application {

    public static void main(String[] args) {
        SpringApplication.run(MallH5Application.class, args);
    }

}
