//package com.pcloud.booksflow.form.config;
//
//import com.alibaba.druid.pool.DruidDataSource;
//import com.alibaba.druid.support.http.StatViewServlet;
//import com.pcloud.booksflow.form.utils.TenantHelper;
//import com.pcloud.common.core.mybatis.interceptor.ExecutorInterceptor;
//import com.pcloud.common.druid.DruidDatasourceBuilder;
//import com.pcloud.common.druid.DruidDefaultProperties;
//import com.pcloud.common.readwrite.datasource.ReadWriteDataSource;
//import com.pcloud.common.readwrite.route.ReadWriteMybatisRouter;
//import com.pcloud.common.readwrite.route.context.ReadWriteLookupKey;
//import com.pcloud.mybatis.Interceptor.MybatisPlusInterceptor;
//import com.pcloud.mybatis.Interceptor.tenant.TenantLineInnerInterceptor;
//import com.pcloud.mybatis.Interceptor.tenant.handler.TenantLineHandler;
//import net.sf.jsqlparser.expression.Expression;
//import net.sf.jsqlparser.expression.LongValue;
//import org.apache.ibatis.plugin.Interceptor;
//import org.apache.ibatis.session.SqlSessionFactory;
//import org.mybatis.spring.SqlSessionFactoryBean;
//import org.mybatis.spring.SqlSessionTemplate;
//import org.mybatis.spring.annotation.MapperScan;
//import org.mybatis.spring.boot.autoconfigure.SpringBootVFS;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.boot.web.servlet.ServletRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.DependsOn;
//import org.springframework.context.annotation.Primary;
//import org.springframework.transaction.TransactionManager;
//
//import javax.sql.DataSource;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.*;
//
//@Configuration
//@MapperScan(basePackages = "com.pcloud.booksflow.form.mybatis.mapper")
//public class BooksflowFormDataSourceConfig {
//    private final Logger logger = LoggerFactory.getLogger(getClass());
//
//    private static final String PREFIX = "booksflowForm";
//
//    public static final String DATASOURCE_NAME = PREFIX + "DataSource";
//    private static final String MASTER_DATASOURCE_NAME = PREFIX + "MasterDataSource";
//    private static final String SLAVE_DATASOURCE_NAME = PREFIX + "SlaveDataSource";
//    public static final String TRANSACTION_MANAGER_NAME = PREFIX + "TransactionManager";
//    public static final String SESSION_FACTORY_NAME = PREFIX + "SqlSessionFactory";
//    public static final String SESSION_TEMPLATE_NAME = PREFIX + "SqlSessionTemplate";
//
//    @Value("${mybatis.mapper-locations}")
//    private String mapperLocations;
//
//    @Value("${mybatis.type-aliases-package}")
//    private String typeAliasesPackage;
//
//    @Bean(DruidDatasourceBuilder.DRUID_DEFAULT_PROPERTIES_NAME)
//    @ConditionalOnMissingBean
//    @ConfigurationProperties(prefix = "spring.datasource")
//    public DruidDefaultProperties druidDefaultProperties() {
//        return new DruidDefaultProperties();
//    }
//
//    @Bean(MASTER_DATASOURCE_NAME)
//    @ConfigurationProperties(prefix = "spring.datasource.booksflow-form.master")
//    public DruidDataSource master() {
//        logger.info("start create master datasource {}", PREFIX);
//        return DruidDatasourceBuilder.createDruidDatasource(druidDefaultProperties());
//    }
//
//    @Bean(SLAVE_DATASOURCE_NAME)
//    @ConfigurationProperties(prefix = "spring.datasource.booksflow-form.slave")
//    public DruidDataSource slave() {
//        logger.info("start create slave datasource {}", PREFIX);
//        return DruidDatasourceBuilder.createDruidDatasource(druidDefaultProperties());
//    }
//
//    @Primary
//    @Bean(DATASOURCE_NAME)
//    @DependsOn({MASTER_DATASOURCE_NAME, SLAVE_DATASOURCE_NAME})
//    public DataSource dataSource(DruidDefaultProperties druidDefaultProperties,
//                                 @Qualifier(MASTER_DATASOURCE_NAME) DruidDataSource master,
//                                 @Qualifier(SLAVE_DATASOURCE_NAME) DruidDataSource slave) throws SQLException, IOException {
//        ReadWriteDataSource ds = new ReadWriteDataSource();
//        ds.setDefaultTargetDataSource(master);
//
//        Map<Object, Object> dataSourceMap = new HashMap<>();
//        dataSourceMap.put(ReadWriteLookupKey.MASTER, master);
//        dataSourceMap.put(ReadWriteLookupKey.SLAVE, slave);
//
//        ds.setTargetDataSources(dataSourceMap);
//        return ds;
//    }
//
//    @Primary
//    @Bean(SESSION_FACTORY_NAME)
//    public SqlSessionFactory sqlSessionFactory(@Qualifier(DATASOURCE_NAME) DataSource dataSource,
//                                               ExecutorInterceptor interceptor,
//                                               ReadWriteMybatisRouter rw) throws Exception {
//        logger.info("【DataSource {}】初始化SqlSessionFactory，<START>", PREFIX);
//        final SqlSessionFactoryBean sessionFactoryBean = DruidDatasourceBuilder.createSqlSessionFactory(dataSource, mapperLocations);
//        logger.info("【DataSource {}】初始化SqlSessionFactory，mapperLocations={}", PREFIX, mapperLocations);
//
//        sessionFactoryBean.setVfs(SpringBootVFS.class);
//        sessionFactoryBean.setTypeAliasesPackage(typeAliasesPackage);
//        sessionFactoryBean.setPlugins(new Interceptor[] { rw, interceptor, mybatisPlusInterceptor()});
//        return sessionFactoryBean.getObject();
//    }
//
//    private MybatisPlusInterceptor mybatisPlusInterceptor() {
//        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
//        TenantLineInnerInterceptor tenant = new TenantHandler(Arrays.asList("tenant_init_status"), "agent_id");
//        interceptor.addInnerInterceptor(tenant);
//        return interceptor;
//    }
//
//
//    public static class TenantHandler extends TenantLineInnerInterceptor {
//        /**
//         * 多租户初始化设置
//         *
//         * @param ignoreTable 忽略的表
//         * @param idName      租户id
//         */
//        public TenantHandler(final List<String> ignoreTable, final String idName) {
//            super(new TenantLineHandler() {
//                @Override
//                public Expression getTenantId() {
//                    String tenantId = String.valueOf(TenantHelper.getTenantId());
//                    return new LongValue(tenantId);
//                }
//
//                // 忽略表,true 表示忽略该表
//                @Override
//                public boolean ignoreTable(String tableName) {
//                    return ignoreTable.contains(tableName);
//                }
//
//                // 多租户的列名自定义
//                @Override
//                public String getTenantIdColumn() {
//                    return idName;
//                }
//            });
//        }
//    }
//
//    @Primary
//    @Bean(TRANSACTION_MANAGER_NAME)
//    public TransactionManager transactionManager(@Qualifier(DATASOURCE_NAME) DataSource dataSource) {
//        return DruidDatasourceBuilder.createTransactionManager(dataSource);
//    }
//
//    @Bean(name = SESSION_TEMPLATE_NAME)
//    @Primary
//    public SqlSessionTemplate sqlSessionTemplate(@Qualifier(SESSION_FACTORY_NAME) SqlSessionFactory sqlSessionFactory,
//                                                 ExecutorInterceptor interceptor) throws Exception {
//        logger.info("【DataSource {}】初始化SqlSessionTemplate，<START>", PREFIX);
//        return new SqlSessionTemplate(sqlSessionFactory);
//    }
//
//    @Bean(DruidDatasourceBuilder.DRUID_STAT_VIEW_SERVLET_BEAN_NAME)
//    @ConditionalOnMissingBean(name = DruidDatasourceBuilder.DRUID_STAT_VIEW_SERVLET_BEAN_NAME)
//    public ServletRegistrationBean<StatViewServlet> druidStatViewServlet(){
//        return DruidDatasourceBuilder.createDruidStatViewServlet();
//    }
//
//
//}
