package org.dromara.system.domain.bo;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class SysDecryptBo {

    /**
     * AES 秘钥经 RSA 加密后的内容，对应 header 的 encrypt-key 值
     */
    @NotEmpty(message = "encryptKey 不能为空")
    private String encryptKey;

    /**
     * 待解密数据
     */
    @NotEmpty(message = "待解密数据不能为空")
    private String data;

}
