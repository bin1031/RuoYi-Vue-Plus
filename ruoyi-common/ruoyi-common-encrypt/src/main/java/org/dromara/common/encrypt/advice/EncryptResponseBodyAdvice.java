package org.dromara.common.encrypt.advice;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.encrypt.annotation.ApiEncrypt;
import org.dromara.common.encrypt.properties.ApiDecryptProperties;
import org.dromara.common.encrypt.utils.EncryptUtils;
import org.dromara.common.encrypt.utils.MethodParameterUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.ArrayList;
import java.util.List;

/**
 * 加密响应参数增强点
 *
 * @author 秋辞未寒
 */
@Slf4j
@Order // 优先级最低，在响应返回之前可能还会存在一些逻辑未处理完成，如果提前进行了加密，会导致未处理的逻辑无法正常执行
@ControllerAdvice
@ConditionalOnProperty(value = ApiDecryptProperties.PREFIX_ENABLED, havingValue = "true")
public class EncryptResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    private final String headerFlag;

    private final String publicKey;

    public EncryptResponseBodyAdvice(final ApiDecryptProperties properties) {
        this.headerFlag = properties.getHeaderFlag();
        this.publicKey = properties.getPublicKey();
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        ApiEncrypt ann = MethodParameterUtils.getAnnotationInParameterOrMethod(returnType, ApiEncrypt.class);
        // 是否有注解 没有注解或注解中的 response()==false 说明不需要加密
        return ann != null && ann.response();
    }

    @Nullable
    @Override
    public Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        if (body == null) {
            return null;
        }
        // 生成秘钥
        String aesPassword = RandomUtil.randomString(32);
        // 秘钥使用 Base64 编码
        String encryptAes = EncryptUtils.encryptByBase64(aesPassword);
        // Rsa 公钥加密 Base64 编码
        String encryptPassword = EncryptUtils.encryptByRsa(encryptAes, publicKey);

        // 设置响应头
        HttpHeaders headers = response.getHeaders();
        // vue 版本需要设置
        // getAccessControlExposeHeaders 方法的返回值可能是 Collections.emptyList() ，所以不能直接 add
        ArrayList<String> accessControlExposeHeaders = CollUtil.newArrayList(headers.getAccessControlExposeHeaders());
        accessControlExposeHeaders.add(headerFlag);
        headers.setAccessControlExposeHeaders(accessControlExposeHeaders);
        headers.setAccessControlAllowOrigin("*");
        headers.setAccessControlAllowMethods(List.of(HttpMethod.values()));
        headers.set(headerFlag, encryptPassword);

        // 原始 body 字符串
        String originalBody;
        if (body instanceof CharSequence bodyString) {
            // 如果body是字符串，则不需要再进行序列化处理，直接加密后返回
            originalBody = bodyString.toString();
        } else {
            // 如果body不是字符串，转为JSON字符串后再进行加密返回
            originalBody = JsonUtils.toJsonString(body);
        }

        // 对内容进行加密
//        String result = EncryptUtils.encryptByAes(originalBody, aesPassword);
//        log.info("API加解密 - 响应加密前的密文：{}", originalBody);
//        log.info("API加解密 - 响应加密后的内容：{}", result);
//        return result;
        return EncryptUtils.encryptByAes(originalBody, aesPassword);
    }

}
