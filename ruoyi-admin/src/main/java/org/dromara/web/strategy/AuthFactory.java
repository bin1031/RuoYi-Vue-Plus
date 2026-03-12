package org.dromara.web.strategy;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 登录策略工厂类(工厂模式)
 * @author shanhan
 */
@Component
public class AuthFactory {

    @Resource
    private List<IAuthStrategy> authStrategyList = new ArrayList<>();

    private final Map<String, IAuthStrategy> authStrategyMap = new HashMap<>();

    @PostConstruct
    public void init() {
        for (IAuthStrategy authStrategy : authStrategyList) {
            String loginType = authStrategy.loginType().getCode();
            authStrategyMap.put(loginType, authStrategy);
        }
    }

    /**
     * 根据登录类型获取实例
     *
     * @author shuai.zhou
     * @date: 2023/11/17 10:53
     * @param: loginType
     * @return: org.dromara.auth.strategy.IAuthStrategy
     */
    public IAuthStrategy getLoginStrategy(String loginType) {
        return authStrategyMap.get(loginType);
    }

}
