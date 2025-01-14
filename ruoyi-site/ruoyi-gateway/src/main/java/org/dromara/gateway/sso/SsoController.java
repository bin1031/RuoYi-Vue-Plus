package org.dromara.gateway.sso;

import cn.dev33.satoken.sso.SaSsoManager;
import cn.dev33.satoken.sso.config.SaSsoClientConfig;
import cn.dev33.satoken.sso.model.SaCheckTicketResult;
import cn.dev33.satoken.sso.name.ParamName;
import cn.dev33.satoken.sso.processor.SaSsoClientProcessor;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaFoxUtil;
import cn.dev33.satoken.util.SaResult;
import org.dromara.common.core.enums.DeviceType;
import org.dromara.gateway.filter.AuthFilter;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 前后台分离架构下集成SSO所需的代码 （SSO-Client端），TODO 后续用户相关接口通过rpc调用获取
 *
 * @author click33
 */
@RestController
public class SsoController {

    // 当前是否登录
    @RequestMapping("/sso/isLogin")
    public Object isLogin() {
        return SaResult.data(StpUtil.isLogin());
    }

    // 返回SSO认证中心登录地址
    @RequestMapping("/sso/getSsoAuthUrl")
    public SaResult getSsoAuthUrl(@RequestParam() String clientLoginUrl) {
        String serverAuthUrl = buildServerAuthUrl(clientLoginUrl, "");
        return SaResult.data(serverAuthUrl);
    }


    // ---------------------- 构建URL ----------------------

    /**
     * 构建URL：Server端 单点登录地址，支持vue页面的url构造
     *
     * @param clientLoginUrl Client端登录地址
     * @param back           回调路径
     * @return [SSO-Server端-认证地址 ]
     */
    public String buildServerAuthUrl(String clientLoginUrl, String back) {
        SaSsoClientConfig ssoConfig = SaSsoManager.getClientConfig();
        ParamName paramName = SaSsoClientProcessor.instance.ssoClientTemplate.paramName;

        // 服务端认证地址，认证地址支持路由地址
        String serverUrl = ssoConfig.splicingAuthUrl();

        // 拼接客户端标识
        String client = ssoConfig.getClient();
        if (SaFoxUtil.isNotEmpty(client)) {
            serverUrl = joinParam(serverUrl, paramName.client, client);
        }


        // 对back地址编码
        back = (back == null ? "" : back);
        back = SaFoxUtil.encodeUrl(back);

        // 开始拼接 sso 统一认证地址，形如：serverAuthUrl = http://xxx.com?redirectUrl=xxx.com?back=xxx.com

        /*
         * 部分 Servlet 版本 request.getRequestURL() 返回的 url 带有 query 参数，形如：http://domain.com?id=1，
         * 如果不加判断会造成最终生成的 serverAuthUrl 带有双 back 参数 ，这个 if 判断正是为了解决此问题
         */
        if (!clientLoginUrl.contains(paramName.back + "=" + back)) {
            clientLoginUrl = joinParam(clientLoginUrl, paramName.back, back);
        }

        // 返回url
        return joinParam(serverUrl, paramName.redirect, SaFoxUtil.encodeUrl(clientLoginUrl));
    }

    /**
     * 在url上拼接上kv参数并返回，支持路由url 拼接
     *
     * @param url   url
     * @param key   参数名称
     * @param value 参数值
     * @return 拼接后的url字符串
     */
    public static String joinParam(String url, String key, Object value) {
        // 如果url或者key为空, 直接返回
        if (!StringUtils.hasText(url) || !StringUtils.hasText(key)) {
            return url;
        }
        String routerUrlSuffix = "";
        int routerUrlIdx = url.indexOf("#/");
        if (routerUrlIdx != -1) {
            routerUrlSuffix = url.substring(routerUrlIdx);
            url = url.substring(0, routerUrlIdx);
        }
        return SaFoxUtil.joinParam(url, key + "=" + value) + routerUrlSuffix;
    }


    // 根据ticket进行登录
    @RequestMapping("/sso/doLoginByTicket")
    public SaResult doLoginByTicket(@RequestParam() String ticket) {
        SaCheckTicketResult ctr = SaSsoClientProcessor.instance.checkTicket(ticket, "/sso/doLoginByTicket");
        SaLoginModel model = new SaLoginModel();
        model.setDevice(DeviceType.PC.getDevice());
        model.setTimeout(ctr.remainSessionTimeout);
        model.setExtra(AuthFilter.CLIENT_KEY, SaSsoManager.getClientConfig().getClient());
        StpUtil.login(ctr.loginId, model);
        return SaResult.data(StpUtil.getTokenValue());
    }


    /*
     * SSO-Client端：处理所有SSO相关请求
     * 		http://{host}:{port}/sso/login			-- Client端登录地址，接受参数：back=登录后的跳转地址
     * 		http://{host}:{port}/sso/logout			-- Client端单点注销地址（isSlo=true时打开），接受参数：back=注销后的跳转地址
     * 		http://{host}:{port}/sso/logoutCall		-- Client端单点注销回调地址（isSlo=true时打开），此接口为框架回调，开发者无需关心
     */
    @RequestMapping("/sso/*")
    public Object ssoRequest() {
        return SaSsoClientProcessor.instance.dister();
    }


    @GetMapping("/sso/getUserInfo")
    public SaResult getUserInfo() {
        //TODO 后续改成统一从指定用户服务取，用户应该通一接口
        return SaResult.data(StpUtil.getTokenSession().get("loginUser"));
    }


}
