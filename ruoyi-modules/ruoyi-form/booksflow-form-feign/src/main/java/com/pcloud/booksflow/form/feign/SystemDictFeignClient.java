package com.pcloud.booksflow.form.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Api(tags = "openfeign-字典项-无租户【所有租户看到的字典都一样】")
@FeignClient(name = BaseConstant.ServiceName, path = BaseConstant.CONTEXT_PATH + "formService/not-agent/field-dict")
public interface SystemDictFeignClient {

    @ApiOperation(value = "批量获取表单字段配置，根据configType")
    @PostMapping("get")
    Map<String, List<FormFieldDictVO>> get(@RequestBody Map<String, FormFieldDictQ> q);

    @ApiOperation(value = "批量获取表单字段配置，根据id")
    @PostMapping("getByIds")
    List<FormFieldDictVO> getByIds(@RequestBody List<Long> ids, @RequestParam Integer deleted);

}
