package org.dromara.demo;


import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceAssistConfiguration;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceCreatorAutoConfiguration;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusLanguageDriverAutoConfiguration;
import io.github.linpeilie.Converter;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.mybatis.config.MybatisPlusConfig;
import org.dromara.common.redis.config.properties.RedissonProperties;
import org.dromara.common.tenant.config.TenantConfig;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

/**
 * 可测试Service层的单元测试
 *
 *
 * @author zhouchang
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, classes = BaseDbUnitTest.Application.class)
@ActiveProfiles("test")
public class BaseDbUnitTest {
    //导入顺序有严格顺序，不能随意调整。
    @Import({
        Converter.class,
        SpringUtils.class,
        DynamicDataSourceProperties.class,
        DynamicDataSourceAssistConfiguration.class,
        DynamicDataSourceCreatorAutoConfiguration.class,
        DynamicRoutingDataSource.class,
        DataSourceTransactionManagerAutoConfiguration.class,
        RedissonProperties.class,
        MybatisPlusLanguageDriverAutoConfiguration.class,
        MybatisPlusConfig.class,
        TenantConfig.class,
        MybatisPlusAutoConfiguration.class,
    })
    public static class Application {
    }

}
