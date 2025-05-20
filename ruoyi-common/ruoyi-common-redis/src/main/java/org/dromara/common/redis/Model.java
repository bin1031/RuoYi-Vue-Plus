package org.dromara.common.redis;

public enum Model {

    //单例
    SINGLE,
    //集群
    CLUSTER,
    //哨兵
    SENTINEL,
    //主从
    MASTER_SLAVE,
    //云托管模式
    REPLICATED
}
