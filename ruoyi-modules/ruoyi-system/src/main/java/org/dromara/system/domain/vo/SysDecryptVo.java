package org.dromara.system.domain.vo;

import lombok.Data;

@Data
public class SysDecryptVo {

    /**
     * 经 RSA 解密后的 AES 秘钥
     */
    private String aesKey;

    /**
     * 解密后的数据
     */
    private String data;

}
