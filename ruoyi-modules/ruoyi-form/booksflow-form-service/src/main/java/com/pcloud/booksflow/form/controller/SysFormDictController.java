package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormDictDTO;
import com.pcloud.booksflow.form.mybatis.entity.FormDict;
import com.pcloud.booksflow.form.service.FormDictService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import com.pcloud.common.dto.ResponseDto;
import com.pcloud.common.page.PageBeanNew;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * FormDict Controller 实现增删改查接口
 *
 */
@Api(tags = "字典-无租户【所有租户看到的字典都一样】")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/not-agent/dict")
public class SysFormDictController {

    @Autowired
    private FormDictService formDictService;

    /**
     * 创建或更新表单字典
     *
     * @param dto 表单字典DTO对象
     * @return 表单字典ID
     */
    @ApiOperation("创建或更新表单字典")
    @PostMapping("/createOrUpdate")
    public ResponseDto<Long> createOrUpdate(@Validated @RequestBody FormDictDTO dto) {
        return new ResponseDto<>(
                TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formDictService.createOrUpdate(dto))
        );
    }

    /**
     * 根据ID获取表单字典
     *
     * @param id 表单字典ID
     * @return 表单字典对象
     */
    @ApiOperation("根据ID获取表单字典")
    @GetMapping("/get")
    public ResponseDto<FormDict> getById(@RequestParam Long id) {
        return new ResponseDto<>(
                TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formDictService.getById(id))
        );
    }

    /**
     * 删除表单字典
     *
     * @param id 表单字典ID
     * @return 删除结果
     */
    @ApiOperation("删除表单字典")
    @GetMapping("/delete")
    public ResponseDto<Integer> delete(@RequestParam Long id) {
        return new ResponseDto<>(
                TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formDictService.delete(id))
        );
    }

    /**
     * 获取表单字典列表
     *
     * @param name        表单字典名称
     * @param code        表单字典编码
     * @param currentPage 当前页码
     * @param numPerPage  每页数量
     * @return 表单字典列表
     */
    @ApiOperation("获取表单字典列表")
    @GetMapping("/list")
    public ResponseDto<PageBeanNew<FormDict>> listByNameAndCode(@RequestParam(required = false) String name,
                                                                @RequestParam(required = false) String code,
                                                                @RequestParam(value = "currentPage", defaultValue = "0") Integer currentPage,
                                                                @RequestParam(value = "numPerPage", defaultValue = "10") Integer numPerPage) {
        return new ResponseDto<>(
                TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formDictService.listByNameAndCode(name, code, currentPage, numPerPage))
        );
    }

}