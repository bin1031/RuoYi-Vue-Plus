//package com.pj.service.impl;
//
//import cn.dev33.satoken.stp.SaLoginModel;
//import cn.dev33.satoken.stp.StpUtil;
//import cn.hutool.json.JSONUtil;
//import com.pj.model.vo.LoginVo;
//import com.pj.model.vo.SysClientVo;
//import com.pj.service.IAuthStrategy;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.dromara.common.core.domain.model.LoginUser;
//import org.dromara.common.core.domain.model.PasswordLoginBody;
//import org.dromara.common.core.utils.ValidatorUtils;
//import org.dromara.common.satoken.utils.LoginSaasHelper;
//import org.dromara.common.tenant.helper.TenantHelper;
//import org.springframework.stereotype.Service;
//
///**
// * 密码认证策略
// *
// * @author Michelle.Chung
// */
//@Slf4j
//@Service("password" + IAuthStrategy.BASE_NAME)
//@RequiredArgsConstructor
//public class PasswordAuthStrategy implements IAuthStrategy {
//
////    private final CaptchaProperties captchaProperties;
////    private final SysLoginService loginService;
////    private final SysUserMapper userMapper;
//
//    @Override
//    public LoginVo login(String body, SysClientVo client) {
//        PasswordLoginBody loginBody = JSONUtil.toBean(body, PasswordLoginBody.class);
//        ValidatorUtils.validate(loginBody);
//        String tenantId = loginBody.getTenantId();
//        String username = loginBody.getUsername();
//        String password = loginBody.getPassword();
//        String code = loginBody.getCode();
//        String uuid = loginBody.getUuid();
//
////        boolean captchaEnabled = captchaProperties.getEnable();
////        // 验证码开关
////        if (captchaEnabled) {
////            validateCaptcha(tenantId, username, code, uuid);
////        }
//        LoginUser loginUser = TenantHelper.dynamic(tenantId, () -> {
////            SysUserVo user = loadUserByUsername(username);
////            loginService.checkLogin(LoginType.PASSWORD, tenantId, username, () -> !BCrypt.checkpw(password, user.getPassword()));
////            // 此处可根据登录用户的数据不同 自行创建 loginUser
////            return loginService.buildLoginUser(user);
//            return buildLoginUser();
//        });
//        loginUser.setClientKey(client.getClientKey());
//        loginUser.setDeviceType(client.getDeviceType());
//        SaLoginModel model = new SaLoginModel();
//        model.setDevice(client.getDeviceType());
//        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
//        // 例如: 后台用户30分钟过期 app用户1天过期
//        model.setTimeout(client.getTimeout());
//        model.setActiveTimeout(client.getActiveTimeout());
//        model.setExtra(LoginSaasHelper.CLIENT_KEY, client.getClientId());
//        // 生成token
//        LoginSaasHelper.login(loginUser, model);
//
//        LoginVo loginVo = new LoginVo();
//        loginVo.setAccessToken(StpUtil.getTokenValue());
//        loginVo.setExpireIn(StpUtil.getTokenTimeout());
//        loginVo.setClientId(client.getClientId());
//        return loginVo;
//    }
//
//    private LoginUser buildLoginUser() {
//        LoginUser loginUser = new LoginUser();
//        loginUser.setTenantId("1");
//        loginUser.setUserId(1L);
//        loginUser.setDeptId(2L);
//        loginUser.setUsername("测试用户登录名");
//        loginUser.setNickname("测试用户名称");
//        loginUser.setUserType("app_user");
//        return loginUser;
//    }
//
//    /**
//     * 校验验证码
//     *
//     * @param username 用户名
//     * @param code     验证码
//     * @param uuid     唯一标识
//     */
////    private void validateCaptcha(String tenantId, String username, String code, String uuid) {
////        String verifyKey = GlobalConstants.CAPTCHA_CODE_KEY + StringUtils.blankToDefault(uuid, "");
////        String captcha = RedisUtils.getCacheObject(verifyKey);
////        RedisUtils.deleteObject(verifyKey);
////        if (captcha == null) {
////            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.expire"));
////            throw new CaptchaExpireException();
////        }
////        if (!code.equalsIgnoreCase(captcha)) {
////            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error"));
////            throw new CaptchaException();
////        }
////    }
////
////    private SysUserVo loadUserByUsername(String username) {
////        SysUserVo user = userMapper.selectVoOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, username));
////        if (ObjectUtil.isNull(user)) {
////            log.info("登录用户：{} 不存在.", username);
////            throw new UserException("user.not.exists", username);
////        } else if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
////            log.info("登录用户：{} 已被停用.", username);
////            throw new UserException("user.blocked", username);
////        }
////        return user;
////    }
//
//}
