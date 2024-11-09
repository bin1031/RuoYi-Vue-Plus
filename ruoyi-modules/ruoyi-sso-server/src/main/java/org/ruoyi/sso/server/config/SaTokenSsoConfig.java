package org.ruoyi.sso.server.config;

import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpLogic;
import org.ruoyi.sso.server.config.satoken.SaPermissionImpl;
import org.ruoyi.sso.server.config.satoken.SaTokenExceptionHandler;
import org.ruoyi.sso.server.config.satoken.LoginSaasHelper;
import org.dromara.common.log.aspect.CommonLogTenantIntercept;
import org.dromara.system.api.model.LoginUser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * sa-token 配置 转移到gateway后鉴权移到gateway
 *
 * @author Lion Li
 */
@Configuration
public class SaTokenSsoConfig {

    @Bean
    public StpLogic getStpLogicJwt() {
        // Sa-Token 整合 jwt (简单模式)
        return new StpLogicJwtForSimple();
    }

    /**
     * 权限接口实现(使用bean注入方便用户替换)
     */
    @Bean
    public StpInterface stpInterface() {
        return new SaPermissionImpl();
    }

    /**
     * 异常处理器
     */
    @Bean
    public SaTokenExceptionHandler saTokenExceptionHandler() {
        return new SaTokenExceptionHandler();
    }


    /**
     * 日志拦截器，记录tenant
     *
     * @return
     */
    @Bean
    public CommonLogTenantIntercept commonLogTenantIntercept() {
        return new CommonLogTenantIntercept() {
            @Override
            public Object getTenantId() {
                return LoginSaasHelper.getTenantId();
            }

            @Override
            public String getUsername() {
                LoginUser loginUser = LoginSaasHelper.getLoginUser();
                if (loginUser != null) {
                    return loginUser.getUsername();
                }
                return null;
            }

            @Override
            public String getDeptName() {
                LoginUser loginUser = LoginSaasHelper.getLoginUser();
                if (loginUser != null) {
                    return loginUser.getDeptName();
                }
                return null;
            }

        };
    }


}
