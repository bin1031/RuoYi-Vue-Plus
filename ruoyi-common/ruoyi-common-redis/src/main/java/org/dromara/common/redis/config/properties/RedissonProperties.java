package org.dromara.common.redis.config.properties;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.dromara.common.redis.Model;
import org.redisson.config.ReadMode;
import org.redisson.config.SubscriptionMode;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * Redisson 配置属性
 *
 * @author Lion Li
 */
@Data
@ConfigurationProperties(prefix = "redisson")
public class RedissonProperties {

    /*
    * 模式
    */
    private Model model= Model.SINGLE;

    /**
     * redis缓存key前缀
     */
    private String keyPrefix;

    /**
     * 线程池数量,默认值 = 当前处理核数量 * 2
     */
    private int threads;

    /**
     * Netty线程池数量,默认值 = 当前处理核数量 * 2
     */
    private int nettyThreads;

    /**
     * 连接空闲超时，单位：毫秒
     */
    private int idleConnectionTimeout;

    /**
     * 命令等待超时，单位：毫秒
     */
    private int timeout;

    /**
     * 客户端名称
     */
    private String clientName;

    /*
    * 连接超时，单位：毫秒
    */
    private Integer connectTimeout = 10000;


    /**
     * 单机服务配置
     */
    private SingleServerConfig singleServerConfig;

    /**
     * 集群服务配置
     */
    private ClusterServersConfig clusterServersConfig;

    @Data
    @NoArgsConstructor
    public static class SingleServerConfig {


        /**
         * 最小空闲连接数
         */
        private int connectionMinimumIdleSize;

        /**
         * 连接池大小
         */
        private int connectionPoolSize;

        /**
         * 发布和订阅连接池大小
         */
        private int subscriptionConnectionPoolSize;

    }

    @Data
    @NoArgsConstructor
    public static class ClusterServersConfig {


        /**
         * master最小空闲连接数
         */
        private int masterConnectionMinimumIdleSize;

        /**
         * master连接池大小
         */
        private int masterConnectionPoolSize;

        /**
         * slave最小空闲连接数
         */
        private int slaveConnectionMinimumIdleSize;

        /**
         * slave连接池大小
         */
        private int slaveConnectionPoolSize;

        /**
         * 发布和订阅连接池大小
         */
        private int subscriptionConnectionPoolSize;

        /**
         * 设置读取操作选择节点的模式。
         * SLAVE - 只在从服务节点里读取。
         * MASTER - 只在主服务节点里读取。
         * MASTER_SLAVE - 在主从服务节点里都可以读取
         */
        private ReadMode readMode;

        /**
         * 设置订阅操作选择节点的模式。
         * SLAVE - 只在从服务节点里订阅。
         * MASTER - 只在主服务节点里订阅
         */
        private SubscriptionMode subscriptionMode;

        /*
        * 负载均衡方式
        */
        private String loadBalancer = "org.redisson.connection.balancer.RoundRobinLoadBalancer";

        /*
        * 订阅连接失败重连间隔时间
        */
        private Integer failedSlaveReconnectionInterval = 3000;

        /*
        * 订阅连接空闲超时
        */
        private Integer failedSlaveCheckInterval = 180000;

        /*
        * 用于发布和订阅连接的最小保持连接数（长连接）
        */
        private Integer subscriptionConnectionMinimumIdleSize=1;

        /*
        * 监测DNS的变化情况的时间间隔
        */
        private Long dnsMonitoringInterval=5000L;

        /*
        * 节点地址
        */
        private List<String> nodeAddresses = new ArrayList();


        /*
        * (集群,哨兵,云托管模特特有) 对Redis集群节点状态扫描的时间间隔。单位是毫秒
        */
        private Integer scanInterval = 1000;

        /*
        * (哨兵模式,云托管,主从模式特有)尝试连接的数据库编号
        */
        private Integer database = 0;

        /*
        * (哨兵模式特有)主服务器的名称是哨兵进程中用来监测主从服务切换情况的
        */
        private String masterName;

    }

}
