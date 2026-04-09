package org.dromara.common.core.domain.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户登录对象
 *
 * @author Lion Li
 */

@Data
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "grantType", visible = true, defaultImpl = LoginBody.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PasswordLoginBody.class, name = "password"),
    @JsonSubTypes.Type(value = SmsLoginBody.class, name = "sms"),
    @JsonSubTypes.Type(value = EmailLoginBody.class, name = "email"),
    @JsonSubTypes.Type(value = SocialLoginBody.class, name = "social"),
    @JsonSubTypes.Type(value = XcxLoginBody.class, name = "xcx")
})
public class LoginBody implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 客户端id
     */
    @NotBlank(message = "{auth.clientid.not.blank}")
    private String clientId;

    /**
     * 授权类型
     */
    @NotBlank(message = "{auth.grant.type.not.blank}")
    private String grantType;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 验证码
     */
    private String code;

    /**
     * 唯一标识
     */
    private String uuid;

}
