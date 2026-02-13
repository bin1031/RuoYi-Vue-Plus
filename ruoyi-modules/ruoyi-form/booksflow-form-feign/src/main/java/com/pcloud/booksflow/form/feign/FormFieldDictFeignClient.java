package com.pcloud.booksflow.form.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictDifyVo;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 表单字段配置 Feign 客户端
 */
@Api(tags = "openfeign-字典项-有租户")
@FeignClient(name = BaseConstant.ServiceName, path = BaseConstant.CONTEXT_PATH + "formService/field-dict")
public interface FormFieldDictFeignClient {

    /**
     * 根据配置类型获取表单字段配置列表
     *
     * @param query 配置类型
     * @return 表单字段配置列表
     */
    @PostMapping("get")
    Map<String, List<FormFieldDictVO>> get(@RequestParam Long agentId,
                                           @RequestBody Map<String, FormFieldDictQ> query);

    /**
     * 批量获取 字典项
     */
    @PostMapping("dict")
    Map<String, List<FormFieldDictVO>> dict(@RequestParam Long agentId,
                                            @RequestBody List<String> configTypes);

    /**
     * items
     */
    @PostMapping("getByIds")
    List<FormFieldDictVO> getByIds(@RequestParam Long agentId,
                                   @RequestBody List<Long> ids,
                                   @RequestParam(required = false) Integer deleted);

    /**
     * 根据code查询字典项，不过滤状态，禁用和显示的都会查，删除的不查
     *
     * @param agentId    agentId
     * @param configType configType
     * @param itemCodes  itemCodes
     * @return list
     */
    @PostMapping("getByCodes")
    List<FormFieldDictVO> getByCodes(@RequestParam Long agentId,
                                     @RequestParam String configType,
                                     @RequestBody List<String> itemCodes);

    /**
     * 根据code查询字典项，不过滤状态，禁用和显示的都会查，删除的不查
     *
     * @param agentId agentId
     * @param q       key->configType, value->itemCodes
     * @return list
     */
    @PostMapping("getByCodesPlus")
    Map<String, List<FormFieldDictVO>> getByCodes(@RequestParam Long agentId, @RequestBody Map<String, Set<String>> q);



    /**
     * 根据code查询字典项
     * 默认只查询第一级别
     * @param agentId    agentId
     * @param configType configType
     * @return list
     */
    @GetMapping("getByCodesByLevel")
    List<FormFieldDictDifyVo> getByCodesByLevel(@RequestParam Long agentId,
                                                @RequestParam String configType,
                                                @RequestParam(required = false) List<Long> parentIds);

}