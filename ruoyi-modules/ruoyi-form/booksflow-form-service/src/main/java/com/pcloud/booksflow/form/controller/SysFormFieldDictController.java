package com.pcloud.booksflow.form.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormFieldDictDTO;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictDifyVo;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.service.FormFieldDictService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * FormFieldDict Controller
 *
 * @author 李郑伟
 */
@Api(tags = "字典项-无租户【所有租户看到的字典都一样】")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/not-agent/field-dict")
public class SysFormFieldDictController {

    @Autowired
    private FormFieldDictService formFieldDictService;

    /**
     * 创建新的表单字段配置
     *
     * @param dto 表单字段配置对象
     * @return 创建后的表单字段配置对象
     */
    @PostMapping("/createOrUpdate")
    public Long createOrUpdate(@RequestBody FormFieldDictDTO dto) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.createOrUpdate(dto));
    }

    /**
     * 根据 configType 获取表单字段配置
     *
     * @param configType 表单字段配置ID
     * @return 表单字段配置对象
     */
    @GetMapping("/getList")
    public List<FormFieldDict> getList(@RequestParam String configType,
                                       @RequestParam(required = false) Long parentId,
                                       @RequestParam(required = false) Integer status,
                                       @RequestParam(required = false) Integer level) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByConfigType(configType, parentId, status, level));
    }

    @GetMapping("/page")
    public IPage<FormFieldDictVO> page(@RequestParam String configType,
                                       @RequestParam(required = false) String queryStr,
                                       @RequestParam(required = false) Integer status,
                                       @RequestParam(value = "currentPage", defaultValue = "0") Integer currentPage,
                                       @RequestParam(value = "numPerPage", defaultValue = "10") Integer numPerPage) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.page(configType, queryStr, status, currentPage, numPerPage));
    }

    @GetMapping("/listByCode")
    public List<FormFieldDict> listByCode(@RequestParam("code") String code) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByConfigType(code, null, 1, null));
    }

    /**
     * 删除表单字段配置，删除的时候会校验是否被其他字典关联
     *
     * @param id 表单字段配置ID
     * @return 删除结果
     */
    @GetMapping("/delete")
    public Integer delete(@RequestParam Long id) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.delete(id));
    }

    /**
     * 更新表单字段配置排序
     *
     * @param id        表单字段配置ID
     * @param sortOrder 排序值
     * @return 更新结果
     */
    @PostMapping("/update-sort")
    public Integer updateSortOrder(@RequestParam Long id, @RequestParam Integer sortOrder) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.updateSortOrder(id, sortOrder));
    }


    /**
     * 更新表单字段配置排序
     *
     * @return 更新结果
     */
    @GetMapping("/getByCodesByLevel")
    public List<FormFieldDictDifyVo> getByCodesByLevel(@RequestParam Long agentId, @RequestParam String configType, @RequestParam(required = false) List<Long> parentIds) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByCodesByLevel(agentId, configType, parentIds));
    }


    /**
     * 更新状态字段
     *
     * @param id     表单字段配置ID
     * @param status 排序值
     * @return 更新结果
     */
    @PostMapping("/update-status")
    public Integer updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.updateStatus(id, status));
    }

    @ApiOperation(value = "批量获取表单字段配置，根据configType")
    @PostMapping("get")
    public Map<String, List<FormFieldDictVO>> get(@RequestBody Map<String, FormFieldDictQ> q) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.get(q));
    }

    @ApiOperation(value = "批量获取表单字段具体项，根据id")
    @PostMapping("getByIds")
    public List<FormFieldDictVO> getByIds(@RequestBody List<Long> ids, @RequestParam(required = false) Integer deleted) {
        return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByIds(ids, deleted));
    }

}
