package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormDictDTO;
import com.pcloud.booksflow.form.api.dto.FormFieldDictDTO;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormDictVO;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.mybatis.entity.FormDict;
import com.pcloud.booksflow.form.service.FormDictService;
import com.pcloud.booksflow.form.service.FormFieldDictService;
import com.pcloud.booksflow.form.service.TenantInitializationService;
import com.pcloud.booksflow.form.utils.UserUtils;
import com.pcloud.common.dto.ResponseDto;
import com.pcloud.common.page.PageBeanNew;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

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
    public ResponseDto<Boolean> copy(@RequestParam Long sourceTenantId, @RequestParam(required = false) Long targetTenantId,
                                     @RequestBody List<String> configTypes) {
        Long targetId;
        if (targetTenantId == null) {
            targetId = Long.parseLong(BaseConstant.TplTenantId);
        } else {
            targetId = targetTenantId;
        }
        return new ResponseDto<>(tenantInitializationService.copyDict(sourceTenantId, targetId, configTypes));
    }

    /**
     * 创建或更新表单字典
     *
     * @param dto 表单字典DTO对象
     * @return 表单字典ID
     */
    @ApiOperation("创建或更新表单字典")
    @PostMapping("/createOrUpdate")
    public ResponseDto<Long> createOrUpdate(@Validated @RequestBody FormDictDTO dto) {
        return new ResponseDto<>(formDictService.createOrUpdate(dto));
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
        return new ResponseDto<>(formDictService.getById(id));
    }

    /**
     * 删除表单字典
     *
     * @param id 表单字典ID
     * @return 删除结果
     */
    @ApiOperation("删除表单字典")
    @PostMapping("/delete")
    public ResponseDto<Integer> delete(@RequestParam Long id) {
        return new ResponseDto<>(formDictService.delete(id));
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
        Long tenantId = UserUtils.getTenantId();
        boolean b = tenantInitializationService.initializeTenant(tenantId);
        log.info("初始化结果：{} {}", tenantId, b);

        return new ResponseDto<>(formDictService.listByNameAndCode(name, code, currentPage, numPerPage));
    }

    /**
     * 导出字典数据为JSON
     *
     * @param configTypes 字典类型集合
     * @return 包含字典数据的响应
     */
    @ApiOperation(value = "导出字典数据")
    @PostMapping("/exportDicts")
    public ResponseDto<List<FormDictVO>> exportDicts(@RequestBody List<String> configTypes) {
        if (configTypes == null || configTypes.isEmpty()) {
            return new ResponseDto<>(Collections.emptyList());
        }

        // 获取字典基本信息
        List<FormDict> formDicts = formDictService.list(configTypes);
        List<FormDictVO> result = new ArrayList<>();

        // 为每个字典类型查询并组装字典项数据
        for (FormDict formDict : formDicts) {
            FormDictVO dictVO = new FormDictVO();
            dictVO.setName(formDict.getName());
            dictVO.setCode(formDict.getCode());
            dictVO.setRemarks(formDict.getRemarks());
            dictVO.setCreatedBy(formDict.getCreatedBy());
            dictVO.setUpdatedBy(formDict.getUpdatedBy());
            dictVO.setCreateTime(formDict.getCreateTime());
            dictVO.setUpdateTime(formDict.getUpdateTime());
            dictVO.setDeleted(formDict.getDeleted());

            // 查询该字典类型的字典项数据
            FormFieldDictQ query = new FormFieldDictQ();
            query.setTree(true); // 返回树形结构
            Map<String, FormFieldDictQ> q = new HashMap<>();
            q.put(formDict.getCode(), query);

            Map<String, List<FormFieldDictVO>> dictData = formFieldDictService.get(q);
            List<FormFieldDictVO> dictItems = dictData.get(formDict.getCode());
            dictVO.setItems(dictItems != null ? dictItems : new ArrayList<>());

            result.add(dictVO);
        }

        return new ResponseDto<>(result);
    }

    /**
     * 导入字典数据
     *
     * @param formDictVOs 导入的字典数据列表
     * @return 导入结果，包括忽略的字典信息
     */
    @ApiOperation(value = "导入字典数据")
    @PostMapping("/importDicts")
    public ResponseDto<Map<String, Object>> importDicts(@RequestBody List<FormDictVO> formDictVOs) {
        Map<String, Object> result = new HashMap<>();

        if (formDictVOs == null || formDictVOs.isEmpty()) {
            result.put("success", false);
            result.put("message", "导入数据为空");
            return new ResponseDto<>(result);
        }

        // 收集所有要导入的字典类型
        Set<String> importConfigTypes = formDictVOs.stream()
                .filter(item -> item != null && item.getCode() != null && item.getName() != null)
                .map(FormDictVO::getCode)
                .collect(Collectors.toSet());

        // 检查要导入的字典类型是否已存在
        importConfigTypes = formDictService.getNotExistConfigCode(importConfigTypes);

        // 导入不存在的字典类型
        List<String> importedConfigTypes = new ArrayList<>();
        List<String> ignoredConfigTypes = new ArrayList<>();

        for (FormDictVO formDictVO : formDictVOs) {
            if (formDictVO == null) {
                continue;
            }
            if (importConfigTypes.contains(formDictVO.getCode())) {
                importedConfigTypes.add(formDictVO.getCode());
                // 字典类型不存在，可以创建
                FormDictDTO dto = new FormDictDTO();
                dto.setName(formDictVO.getName());
                dto.setCode(formDictVO.getCode());
                dto.setRemarks(formDictVO.getRemarks());
                // 导入字典项
                formDictService.createOrUpdate(dto);

                List<FormFieldDictVO> itemsToImport = formDictVO.getItems();
                if (itemsToImport != null && !itemsToImport.isEmpty()) {
                    importFormFieldDicts(itemsToImport, formDictVO.getCode());
                }
            } else {
                // 字典类型已存在，跳过
                ignoredConfigTypes.add(formDictVO.getCode() + " (因字典类型已存在而忽略)");
            }
        }

        // 构建返回结果
        result.put("success", true);
        result.put("message", "字典数据导入完成");
        result.put("importedConfigTypes", importedConfigTypes);
        result.put("ignoredConfigTypes", ignoredConfigTypes);

        return new ResponseDto<>(result);
    }

    /**
     * 导入字典项数据 TODO 导入性能优化
     *
     * @param itemsToImport 要导入的字典项列表
     * @param configType    字典类型
     */
    private void importFormFieldDicts(List<FormFieldDictVO> itemsToImport, String configType) {
        if (itemsToImport == null || itemsToImport.isEmpty()) return;

        for (FormFieldDictVO item : itemsToImport) {

            // 创建DTO对象并导入
            FormFieldDictDTO dto = new FormFieldDictDTO();
            dto.setName(item.getName());
            dto.setCode(item.getCode());
            dto.setConfigType(configType);
            dto.setStatus(item.getStatus() == null ? 1 : item.getStatus());
            dto.setSortOrder(item.getSortOrder());
            dto.setParentId(item.getParentId());

            //TODO 导入这里还有问题
//            dto.setOtherFields(item.getOtherFields());

            Long newItemId = formFieldDictService.createOrUpdate(dto);

            // 递归处理子节点
            if (item.getChildren() != null && !item.getChildren().isEmpty()) {
                // 更新子节点的父ID为新创建的ID
                for (FormFieldDictVO child : item.getChildren()) {
                    child.setParentId(newItemId);
                }
                importFormFieldDicts(item.getChildren(), configType);
            }
        }
    }

}