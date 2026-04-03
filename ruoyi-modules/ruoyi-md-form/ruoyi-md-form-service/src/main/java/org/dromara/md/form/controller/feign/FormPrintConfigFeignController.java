package org.dromara.md.form.controller.feign;

import org.dromara.md.form.api.constant.BaseConstant;
import org.dromara.md.form.api.vo.FormPrintConfigVO;
import org.dromara.md.form.feign.FormPrintConfigFeignClient;
import org.dromara.md.form.service.FormPrintConfigService;
import org.dromara.common.tenant.helper.TenantHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "formService/form-print-config")
public class FormPrintConfigFeignController implements FormPrintConfigFeignClient {

    @Autowired
    private FormPrintConfigService formPrintConfigService;

    /**
     * 根据表单ID获取表单打印配置
     *
     * @param formCode 表单code
     * @return 表单打印配置对象
     */
    @GetMapping("get")
    @Override
    public FormPrintConfigVO get(@RequestParam Long agentId, @RequestParam String formCode) {
        return TenantHelper.dynamic(agentId.toString(), () -> formPrintConfigService.getByFormCode(formCode));
    }

}
