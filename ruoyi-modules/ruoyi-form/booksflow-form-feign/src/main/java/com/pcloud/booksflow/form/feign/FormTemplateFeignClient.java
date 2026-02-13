package com.pcloud.booksflow.form.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.vo.FormTemplateVO;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Api(tags = "openfeign-表单模板")
@FeignClient(name = BaseConstant.ServiceName, path = BaseConstant.CONTEXT_PATH + "formService/template")
public interface FormTemplateFeignClient {

    /**
     * 批量创建修改日志记录
     *
     * @return 创建条数
     */
    @GetMapping("get/maxVersion")
    FormTemplateVO getMaxVersion(@RequestParam Long agentId, @RequestParam String formCode);


    @GetMapping("get/maxVersionPlus")
    FormTemplateVO getMaxVersion(@RequestParam Long agentId,
                                 @RequestParam String formCode,
                                 @RequestParam(required = false) Boolean show,
                                 @RequestParam(required = false) Boolean tree);

    /**
     * templateId 查询所有字段
     *
     * @param agentId agentId
     * @param id      templateId
     * @param show    是否显示
     * @param tree    返回树状结构
     * @return FormTemplateVO
     */
    @GetMapping("get")
    FormTemplateVO getById(@RequestParam Long agentId,
                           @RequestParam Long id,
                           @RequestParam(required = false) Boolean show,
                           @RequestParam(required = false) Boolean tree);

}