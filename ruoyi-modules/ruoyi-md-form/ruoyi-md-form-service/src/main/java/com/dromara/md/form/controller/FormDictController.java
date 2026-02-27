package com.dromara.md.form.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dromara.md.form.api.constant.BaseConstant;
import com.dromara.md.form.api.dto.FormDictDTO;
import com.dromara.md.form.api.dto.FormDictImportDTO;
import com.dromara.md.form.api.vo.FormDictVO;
import com.dromara.md.form.mybatis.entity.FormDict;
import com.dromara.md.form.service.FormDictService;
import com.dromara.md.form.service.FormFieldDictService;
import com.dromara.md.form.service.TenantInitializationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.tenant.helper.LoginHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * FormDict Controller 实现增删改查接口
 *
 * @author your-name
 */
@Api(tags = "字典-有租户")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/dict")
@Slf4j
public class FormDictController {

    @Autowired
    private FormDictService formDictService;
    @Autowired
    private FormFieldDictService formFieldDictService;
    @Autowired
    private TenantInitializationService tenantInitializationService;

    /**
     * 后端自用-勿动！！！-设置成模板
     */
    @ApiOperation(value = "后端自用-勿动！！！-设置成模板")
    @PostMapping("/copy")
    public Boolean copy(@RequestParam Long sourceTenantId, @RequestParam(required = false) Long targetTenantId,
                                     @RequestBody List<String> configTypes) {
        Long targetId;
        if (targetTenantId == null) {
            targetId = Long.parseLong(BaseConstant.TplTenantId);
        } else {
            targetId = targetTenantId;
        }
        return tenantInitializationService.copyDict(sourceTenantId, targetId, configTypes);
    }

    /**
     * 创建或更新表单字典
     *
     * @param dto 表单字典DTO对象
     * @return 表单字典ID
     */
    @ApiOperation("创建或更新表单字典")
    @PostMapping("/createOrUpdate")
    public Long createOrUpdate(@Validated @RequestBody FormDictDTO dto) {
        return formDictService.createOrUpdate(dto);
    }

    /**
     * 根据ID获取表单字典
     *
     * @param id 表单字典ID
     * @return 表单字典对象
     */
    @ApiOperation("根据ID获取表单字典")
    @GetMapping("/get")
    public FormDict getById(@RequestParam Long id) {
        return formDictService.getById(id);
    }

    /**
     * 删除表单字典
     *
     * @param id 表单字典ID
     * @return 删除结果
     */
    @ApiOperation("删除表单字典")
    @PostMapping("/delete")
    public Integer delete(@RequestParam Long id) {
        return formDictService.delete(id);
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
    public IPage<FormDict> listByNameAndCode(@RequestParam(required = false) String name,
                                             @RequestParam(required = false) String code,
                                             @RequestParam(value = "currentPage", defaultValue = "0") Integer currentPage,
                                             @RequestParam(value = "numPerPage", defaultValue = "10") Integer numPerPage) {
        Long tenantId = Long.valueOf(LoginHelper.getTenantId());
        boolean b = tenantInitializationService.initializeTenant(tenantId);
        log.info("初始化结果：{} {}", tenantId, b);

        return formDictService.listByNameAndCode(name, code, currentPage, numPerPage);
    }

    /**
     * 导出字典数据为JSON
     *
     * @param configTypes 字典类型集合
     * @return 包含字典数据的响应
     */
    @ApiOperation(value = "导出字典数据")
    @PostMapping("/exportDicts")
    public List<FormDictVO> exportDicts(@RequestBody List<String> configTypes) {
        List<FormDictVO> result = formDictService.exportDicts(configTypes);
        return result;
    }

    /**
     * 导入字典数据
     *
     * @param formDictImportDTOs 导入的字典数据列表
     * @return 导入结果，包括忽略的字典信息
     */
    @ApiOperation(value = "导入字典数据")
    @PostMapping("/importDicts")
    public Map<String, Object> importDicts(@RequestBody List<FormDictImportDTO> formDictImportDTOs) {
        Map<String, Object> result = formDictService.importDicts(formDictImportDTOs);
        return result;
    }

}
