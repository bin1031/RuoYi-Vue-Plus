package org.dromara.system.controller.decrypt;

import org.dromara.common.core.domain.R;
import org.dromara.system.domain.bo.SysDecryptBo;
import org.dromara.system.domain.vo.SysDecryptVo;
import org.dromara.common.encrypt.properties.ApiDecryptProperties;
import org.dromara.common.encrypt.utils.EncryptUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;

/**
 * 请求/响应解密
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tool/decrypt")
public class SysDecryptController {

    private final ApiDecryptProperties properties;

    /**
     * 请求解密
     */
    @PostMapping("/request")
    @SaCheckPermission("tool:decrypt:query")
    public R<SysDecryptVo> decryptRequest(@Validated @RequestBody SysDecryptBo bo) {
        String aesKey = EncryptUtils.decryptByRsa(bo.getEncryptKey(), properties.getPrivateKey());
        String data = EncryptUtils.decryptByAes(bo.getData(), EncryptUtils.decryptByBase64(aesKey));
        SysDecryptVo vo = new SysDecryptVo();
        vo.setAesKey(aesKey);
        vo.setData(data);
        return R.ok(vo);
    }

    /**
     * 响应解密
     */
    @PostMapping("/response")
    @SaCheckPermission("tool:decrypt:query")
    public R<SysDecryptVo> decryptResponse(@Validated @RequestBody SysDecryptBo bo) {
        String aesKey = EncryptUtils.decryptByRsa(bo.getEncryptKey(), properties.getPrivateKeyResponse());
        String data = EncryptUtils.decryptByAes(bo.getData(), EncryptUtils.decryptByBase64(aesKey));
        SysDecryptVo vo = new SysDecryptVo();
        vo.setAesKey(aesKey);
        vo.setData(data);
        return R.ok(vo);
    }

}
