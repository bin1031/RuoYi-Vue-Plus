package org.dromara.common.satoken.core;

import cn.dev33.satoken.jwt.SaJwtTemplate;
import cn.dev33.satoken.jwt.exception.SaJwtException;
import cn.dev33.satoken.util.SaFoxUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONException;
import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTException;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;
import org.dromara.common.satoken.properties.SaTokenRsaProperties;

import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Objects;

/**
 * 自定义 jwt 模版
 *
 * @author T
 */
public class CustomSaJwtTemplate extends SaJwtTemplate {
    private PublicKey publicKey;
    private PrivateKey privateKey;

    public CustomSaJwtTemplate(SaTokenRsaProperties properties) {
        this.publicKey = SecureUtil.rsa(null,properties.getPublicKey()).getPublicKey();
        this.privateKey = SecureUtil.rsa(properties.getPrivateKey(),null).getPrivateKey();
    }

    @Override
    public String generateToken(JWT jwt, String keyt) {
        return jwt.setSigner(this.createSigner(privateKey)).sign();
    }

    public JWTSigner createSigner(Key key) {
        if (SaFoxUtil.isEmpty(key)) {
            throw new SaJwtException("请配置 RSA 密钥");
        }
        return JWTSignerUtil.rs256(key);
    }

    @Override
    public JWT parseToken(String token, String loginType, String keyt, boolean isCheckTimeout) {
        if (SaFoxUtil.isEmpty(keyt)) {
            throw new SaJwtException("请配置 jwt 秘钥");
        } else if (token == null) {
            throw new SaJwtException("jwt 字符串不可为空");
        } else {
            JWT jwt;
            try {
                jwt = JWT.of(token);
            } catch (JSONException | JWTException e) {
                throw (new SaJwtException("jwt 解析失败：" + token, e)).setCode(30201);
            }

            JSONObject payloads = jwt.getPayloads();
            boolean verify = jwt.setSigner(this.createSigner(publicKey)).verify();
            if (!verify) {
                throw (new SaJwtException("jwt 签名无效：" + token)).setCode(30202);
            } else if (!Objects.equals(loginType, payloads.getStr("loginType"))) {
                throw (new SaJwtException("jwt loginType 无效：" + token)).setCode(30203);
            } else {
                if (isCheckTimeout) {
                    Long effTime = payloads.getLong("eff", 0L);
                    if (effTime != -1L && (effTime == null || effTime < System.currentTimeMillis())) {
                        throw (new SaJwtException("jwt 已过期：" + token)).setCode(30204);
                    }
                }

                return jwt;
            }
        }
    }

    @Override
    public long getTimeout(String token, String loginType, String keyt) {
        if (token == null) {
            return -2L;
        } else {
            JWT jwt;
            try {
                jwt = JWT.of(token);
            } catch (JWTException var8) {
                return -2L;
            }

            JSONObject payloads = jwt.getPayloads();
            boolean verify = jwt.setSigner(this.createSigner(publicKey)).verify();
            if (!verify) {
                return -2L;
            } else if (!Objects.equals(loginType, payloads.getStr("loginType"))) {
                return -2L;
            } else {
                Long effTime = (Long) payloads.get("eff", Long.class);
                if (effTime == -1L) {
                    return -1L;
                } else {
                    return effTime != null && effTime >= System.currentTimeMillis() ? (effTime - System.currentTimeMillis()) / 1000L : -2L;
                }
            }
        }
    }
}
