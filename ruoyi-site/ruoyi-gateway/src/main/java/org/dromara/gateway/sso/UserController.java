package org.dromara.gateway.sso;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user/getUserInfo")
    public SaResult getUserInfo() {
        //TODO 后续改成统一从指定用户服务取，用户应该通一接口
        return SaResult.data(StpUtil.getTokenSession().get("loginUser"));
    }


}
