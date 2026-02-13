package com.pcloud.booksflow.form.controller.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.vo.FormTemplateVO;
import com.pcloud.booksflow.form.feign.FormTemplateFeignClient;
import com.pcloud.booksflow.form.service.FormTemplateService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * FormTemplate Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "formService/template")
public class FormTemplateFeignController implements FormTemplateFeignClient {

    @Autowired
    private FormTemplateService formTemplateService;

    /**
     *
     * @return 表单模板列表
     */
    @Override
    public FormTemplateVO getMaxVersion(Long agentId, String formCode) {
        return TenantHelper.dynamic(agentId.toString(), () -> formTemplateService.getVOMaxVersion(formCode, null, true));
    }

    /**
     *
     * @return 表单模板列表
     */
    @Override
    public FormTemplateVO getMaxVersion(Long agentId, String formCode, Boolean show, Boolean tree) {
        return TenantHelper.dynamic(agentId.toString(), () -> formTemplateService.getVOMaxVersion(formCode, show, tree));
    }

    /**
     * 根据ID获取表单模板
     *
     * @param id 表单模板ID
     * @return 表单模板对象
     */
    @Override
    public FormTemplateVO getById(Long agentId,
                                  Long id,
                                  Boolean show,
                                  Boolean tree) {
        return TenantHelper.dynamic(agentId.toString(), () -> formTemplateService.getVOById(id, show, tree));
    }

}