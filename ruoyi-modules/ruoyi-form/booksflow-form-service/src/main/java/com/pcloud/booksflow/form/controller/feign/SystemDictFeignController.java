package com.pcloud.booksflow.form.controller.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.feign.SystemDictFeignClient;
import com.pcloud.booksflow.form.service.FormFieldDictService;
import com.pcloud.booksflow.form.utils.TenantHelper;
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