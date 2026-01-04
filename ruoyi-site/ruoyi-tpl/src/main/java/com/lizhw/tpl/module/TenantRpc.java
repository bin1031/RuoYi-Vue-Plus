package com.lizhw.tpl.module;

//import com.lizhw.tpl.config.FeignInterceptor;
//import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(
//        name = "saas-tenant-admin",                 // 服务名称
//        configuration = FeignInterceptor.class        // 请求拦截器 （关键代码）

/// /        fallbackFactory = SpCfgInterfaceFallback.class    // 服务降级处理
//)
public interface TenantRpc {

    @GetMapping(value = "/auth/code")
    Object emailCode();


    @GetMapping(value = "/system/client/{id}")
    Object getInfo(@PathVariable Long id);

}
