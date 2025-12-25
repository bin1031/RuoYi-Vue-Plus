package org.dromara.common.encrypt.advice;

import cn.hutool.core.io.IoUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.HttpStatus;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.encrypt.annotation.ApiEncrypt;
import org.dromara.common.encrypt.properties.ApiDecryptProperties;
import org.dromara.common.encrypt.utils.EncryptUtils;
import org.dromara.common.encrypt.utils.MethodParameterUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.MethodParameter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

/**
 * 请求参数解密增强点
 *
 * @author 秋辞未寒
 */
@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE) // 优先级最高，先把请求参数解密，后面的流程可能需要用到，如果不先解密，则可能无法转成正确的对象实例参数
@ControllerAdvice
@ConditionalOnProperty(value = ApiDecryptProperties.PREFIX_ENABLED, havingValue = "true")
public class DecryptRequestBodyAdvice extends RequestBodyAdviceAdapter {

    private final String headerFlag;

    private final String privateKey;

    public DecryptRequestBodyAdvice(final ApiDecryptProperties properties) {
        this.headerFlag = properties.getHeaderFlag();
        this.privateKey = properties.getPrivateKey();
    }

    @Override
    public boolean supports(MethodParameter methodParameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) {
        return MethodParameterUtils.hasAnnotationInParameterOrMethod(methodParameter, ApiEncrypt.class);
    }

    @Override
    public HttpInputMessage beforeBodyRead(HttpInputMessage inputMessage, MethodParameter parameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) throws IOException {
        ApiEncrypt ann = MethodParameterUtils.getAnnotationInParameterOrMethod(parameter, ApiEncrypt.class);
        // 是否有注解，有就报错，没有放行
        Assert.state(ann != null, "No ApiEncrypt annotation");

        InputStream body = inputMessage.getBody();
        HttpHeaders headers = inputMessage.getHeaders();

        // 获取加密标头
        String headerRsa = headers.getFirst(headerFlag);

        // 检查是否存在加密标头
        if (StringUtils.isBlank(headerRsa)) {
            throw new ServiceException("没有访问权限，请联系管理员授权", HttpStatus.FORBIDDEN);
        }

        // 获取 AES 密码 采用 RSA 加密
        String decryptAes = EncryptUtils.decryptByRsa(headerRsa, privateKey);
        // 解密 AES 密码
        String aesPassword = EncryptUtils.decryptByBase64(decryptAes);
        byte[] readBytes = IoUtil.readBytes(body, false);
        String requestBody = new String(readBytes, StandardCharsets.UTF_8);
        // 解密 body 采用 AES 加密
        String decryptBody = EncryptUtils.decryptByAes(requestBody, aesPassword);

//        log.info("API加解密 - 请求解密前的密文：{}", requestBody);
//        log.info("API加解密 - 请求解密后的内容：{}", decryptBody);

        byte[] bodyBytes = decryptBody.getBytes(StandardCharsets.UTF_8);

        return new HttpInputMessage() {
            @Override
            public InputStream getBody() throws IOException {
                return new ByteArrayInputStream(bodyBytes);
            }

            @Override
            public HttpHeaders getHeaders() {
                return headers;
            }
        };
    }
}
