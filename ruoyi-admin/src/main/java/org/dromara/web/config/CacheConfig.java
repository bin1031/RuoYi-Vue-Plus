package org.dromara.web.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Configuration
public class CacheConfig {



    @Bean(name = "booleanCache")
    public Cache<String, Boolean> booleanCache() {
        // 创建guava cache
        return Caffeine.newBuilder()
                //cache的初始容量
                .initialCapacity(10)
                //cache最大缓存数
                .maximumSize(48)
                .build();
    }


    /**
     * 2小时超时
     */
    @Bean(name = "tokenCache")
    public Cache<String, String> tokenCache() {
        // 创建guava cache
        return Caffeine.newBuilder()
                //cache的初始容量
                .initialCapacity(2)
                //cache最大缓存数
                .maximumSize(5)
                //设置写缓存后n秒钟过期
                .expireAfterWrite(2, TimeUnit.HOURS)
                //设置读写缓存后n秒钟过期,实际很少用到,类似于expireAfterWrite
                //.expireAfterAccess(60, TimeUnit.SECONDS)
                .build();
    }


    @Bean
    public Cache<String, Map<String,String>> cacheCommonMapString() {
        // 创建guava cache
        return Caffeine.newBuilder()
                //cache的初始容量
                .initialCapacity(20)
                //cache最大缓存数
                .maximumSize(200)
                .build();
    }



}
