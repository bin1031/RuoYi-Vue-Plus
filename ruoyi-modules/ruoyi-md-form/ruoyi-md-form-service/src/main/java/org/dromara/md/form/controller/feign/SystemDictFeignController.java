package org.dromara.md.form.controller.feign;

import org.dromara.md.form.api.constant.BaseConstant;
import org.dromara.md.form.api.dto.FormFieldDictQ;
import org.dromara.md.form.api.vo.FormFieldDictVO;
import org.dromara.md.form.feign.SystemDictFeignClient;
import org.dromara.md.form.service.FormFieldDictService;
import org.dromara.common.tenant.helper.TenantHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * NotAgentFormFieldDictFeignController
 *
 * @author 李郑伟
 */
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "formService/not-agent/field-dict")
public class SystemDictFeignController implements SystemDictFeignClient {

    @Autowired
    private FormFieldDictService formFieldDictService;

    @Override
    public Map<String, List<FormFieldDictVO>> get(Map<String, FormFieldDictQ> q) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.get(q));
    }

    @Override
    public List<FormFieldDictVO> getByIds(List<Long> ids, Integer deleted) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByIds(ids, deleted));
    }


}
