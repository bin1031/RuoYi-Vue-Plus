package org.dromara.common.satoken.utils;

import cn.hutool.crypto.SecureUtil;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

/**
 * RSA工具类
 * 生成密钥对
 *
 * @author T
 */
public class RSAUtil {
    public static void main(String[] args) throws Exception {
        generateKeys();
    }
    public static void generateKeys() throws Exception {
        KeyPair keyPair = SecureUtil.generateKeyPair("RSA", 2048);
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        String publicKeyBase64String = Base64.getEncoder().encodeToString(publicKey.getEncoded());
        String privateKeyBase64String = Base64.getEncoder().encodeToString(privateKey.getEncoded());

        // 保存到配置文件
        System.out.println("sa-token.ras.publicKey: " + publicKeyBase64String);
        System.out.println("sa-token.ras.privateKey: " + privateKeyBase64String);
    }
}
