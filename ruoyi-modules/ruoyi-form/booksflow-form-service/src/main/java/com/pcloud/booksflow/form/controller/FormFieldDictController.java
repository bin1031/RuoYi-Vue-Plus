package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.constant.FormFieldDictType;
import com.pcloud.booksflow.form.api.dto.FormFieldDictDTO;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.service.FormDictService;
import com.pcloud.booksflow.form.service.FormFieldDictService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import com.pcloud.common.dto.ResponseDto;
import com.pcloud.common.page.PageBeanNew;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * FormFieldDict Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@Api(tags = "字典项-有租户")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "form/field-dict")
public class FormFieldDictController {

    @Autowired
    private FormFieldDictService formFieldDictService;
    @Autowired
    private FormDictService formDictService;

    /**
     * 创建新的表单字段配置
     *
     * @param dto 表单字段配置对象
     * @return 创建后的表单字段配置对象
     */
    @PostMapping("/createOrUpdate")
    public ResponseDto<Long> createOrUpdate(@RequestBody FormFieldDictDTO dto) {
        return new ResponseDto<>(formFieldDictService.createOrUpdate(dto));
    }

    /**
     * 根据configType获取表单字段配置
     *
     * @param configType 表单字段配置ID
     * @return 表单字段配置对象
     */
    @GetMapping("/getList")
    public ResponseDto<List<FormFieldDict>> getList(@RequestParam String configType,
                                                    @RequestParam(required = false) Long parentId,
                                                    @RequestParam(required = false) Integer status,
                                                    @RequestParam(required = false) Integer level) {
        return new ResponseDto<>(formFieldDictService.getByConfigType(configType, parentId, status,level));
    }

    @GetMapping("/page")
    public ResponseDto<PageBeanNew<FormFieldDictVO>> page(@RequestParam String configType,
                                                          @RequestParam(required = false) String queryStr,
                                                          @RequestParam(required = false) Integer status,
                                                          @RequestParam(value = "currentPage", defaultValue = "0") Integer currentPage,
                                                          @RequestParam(value = "numPerPage", defaultValue = "10") Integer numPerPage) {
        return new ResponseDto<>(formFieldDictService.page(configType, queryStr,status, currentPage, numPerPage));
    }

    @ApiOperation(value = "批量获取 表单字段配置，根据configType")
    @PostMapping("get")
    public ResponseDto<Map<String, List<FormFieldDictVO>>> get(@RequestBody Map<String, FormFieldDictQ> q) {
        Map<String, List<FormFieldDictVO>> map1 = formFieldDictService.get(q);
        //比较 q在data中不存在的key
        Map<String, FormFieldDictQ> q2 = new HashMap<>();
        Set<String> configCodes = formDictService.getNotExistConfigCode(q.keySet());
        q.forEach((key, value) -> {
            if (configCodes.contains(key)) {
                q2.put(key, q.get(key));
            }
        });
        //查询 通用字典，不区分租户
        Map<String, List<FormFieldDictVO>> map2 = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.get(q2));
        map1.putAll(map2);
        return new ResponseDto<>(map1);
    }

    @ApiOperation(value = "批量获取 表单字段配置，根据configType")
    @PostMapping("dict")
    public ResponseDto<Map<String, List<FormFieldDictVO>>> dict(@RequestBody List<String> q) {
        if (q == null) {
            return new ResponseDto<>(new HashMap<>());
        }
        Map<String, FormFieldDictQ> map = new HashMap<>();
        q.stream().distinct().forEach(key -> map.put(key, null));
        return get(map);
    }

    /**
     * 删除表单字段配置，删除的时候会校验是否被其他字典关联
     *
     * @param id 表单字段配置ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    public ResponseDto<Integer> delete(@RequestParam Long id) {
        return new ResponseDto<>(formFieldDictService.delete(id));
    }

    /**
     * 更新表单字段配置排序
     *
     * @param id        表单字段配置ID
     * @param sortOrder 排序值
     * @return 更新结果
     */
    @PostMapping("/update-sort")
    public ResponseDto<Integer> updateSortOrder(@RequestParam Long id, @RequestParam Integer sortOrder) {
        return new ResponseDto<>(formFieldDictService.updateSortOrder(id, sortOrder));
    }


    /**
     * 更新状态字段
     *
     * @param id     表单字段配置ID
     * @param status 排序值
     * @return 更新结果
     */
    @PostMapping("/update-status")
    public ResponseDto<Integer> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        return new ResponseDto<>(formFieldDictService.updateStatus(id, status));
    }


    /**
     * 获取表单列表
     *
     * @return allConfigType
     */
    @GetMapping("allConfigType")
    public ResponseDto<Map<String, String>> allConfigType() {
        return new ResponseDto<>(FormFieldDictType.getMap());
    }

}