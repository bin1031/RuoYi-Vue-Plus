package com.pcloud.booksflow.form.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.vo.FormPrintConfigVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Api(tags = "openfeign-表单打印配置")
@FeignClient(name = BaseConstant.ServiceName, path = BaseConstant.CONTEXT_PATH + "formService/form-print-config")
public interface FormPrintConfigFeignClient {

    /**
     * 批量创建修改日志记录
     *
     * @return 创建条数
     */
    @ApiOperation("根据表单ID获取表单打印配置")
    @GetMapping("get")
    FormPrintConfigVO get(@RequestParam Long agentId, @RequestParam String formCode);


}