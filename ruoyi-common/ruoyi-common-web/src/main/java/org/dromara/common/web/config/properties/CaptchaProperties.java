package org.dromara.common.web.config.properties;

import org.dromara.common.web.enums.CaptchaCategory;
import lombok.Data;
import org.dromara.common.web.enums.InputCaptchaType;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 验证码 配置属性
 *
 * @author Lion Li
 */
@Data
@ConfigurationProperties(prefix = "security.captcha")
public class CaptchaProperties {

    private Boolean enable;

    /**
     * 验证码类型
     */
    private String type;

    /**
     * 输入验证码的相关配置
     */
    private InputCaptchaProperties input;

    /**
     * 行为验证码的相关配置
     */
    private ActCaptchaProperties act;

    @Data
    public static class InputCaptchaProperties {

        /**
         * 验证码类型 math 数组计算, char 字符验证
         */
        private InputCaptchaType type;

        /**
         * 验证码类别 line 线段干扰, circle 圆圈干扰, shear 扭曲干扰, random 随机行为验证码
         */
        private CaptchaCategory category;

        /**
         * 数字验证码位数
         */
        private Integer numberLength;

        /**
         * 字符验证码长度
         */
        private Integer charLength;
    }

    @Data
    public static class ActCaptchaProperties {

        /**
         * 行为验证码类型 random 随机行为验证码
         */
        private String type;
    }
}
