package org.dromara.web.domain.bo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.system.domain.bo.SysUserPasswordBo;
import org.hibernate.validator.constraints.Length;

import static org.dromara.common.core.constant.UserConstants.USERNAME_MAX_LENGTH;
import static org.dromara.common.core.constant.UserConstants.USERNAME_MIN_LENGTH;

@Data
public class EqSysUserPasswordBo extends SysUserPasswordBo {
    /**
     * 用户名
     */
    @NotBlank(message = "{user.username.not.blank}")
    @Length(min = USERNAME_MIN_LENGTH, max = USERNAME_MAX_LENGTH, message = "{user.username.length.valid}")
    private String username;
    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 验证码
     */
    private String code;
    /**
     * 新密码
     */
    @NotBlank(message = "新密码不能为空")
    private String newPassword;
    /**
     * 旧密码
     */
    private String oldPassword;

}
