package org.dromara.md.form.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.md.form.api.dto.FormDictDTO;
import org.dromara.md.form.api.dto.FormDictImportDTO;
import org.dromara.md.form.api.dto.FormFieldDictImportDTO;
import org.dromara.md.form.api.dto.FormFieldDictQ;
import org.dromara.md.form.api.vo.FormDictVO;
import org.dromara.md.form.api.vo.FormFieldDictVO;
import org.dromara.md.form.mybatis.entity.FormDict;
import org.dromara.md.form.mybatis.mapper.FormDictMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * FormDict Service 实现增删改查业务逻辑
 */
@Slf4j
@Service
public class FormDictService extends ServiceImpl<FormDictMapper, FormDict> {

    @Autowired
    private FormFieldDictService formFieldDictService;

    /**
     * 创建或更新表单字典
     *
     * @param dto 表单字典DTO对象
     * @return 表单字典ID
     */
    public Long createOrUpdate(FormDictDTO dto) {
        // 检查code是否已存在（排除自己）
        if (countByCode(dto.getCode(), dto.getId()) > 0) {
            throw new ServiceException("编码已存在: " + dto.getCode());
        }
        if (countByName(dto.getName(), dto.getId()) > 0) {
            throw new ServiceException("名称已存在: " + dto.getName());
        }

        if (dto.getId() == null) {
            // 创建新的表单字典
            FormDict entity = new FormDict();
            BeanUtil.copyProperties(dto, entity);
            entity.setDeleted(0);
            entity.setCreatedBy(LoginHelper.getUserId());
            entity.setCreateTime(new Date());
            baseMapper.insert(entity);
            return entity.getId();
        } else {
            // 更新现有的表单字典
            FormDict entity = new FormDict();
            BeanUtil.copyProperties(dto, entity);
            entity.setId(dto.getId());
            entity.setUpdatedBy(LoginHelper.getUserId());
            entity.setUpdateTime(new Date());
            baseMapper.updateById(entity);
            return entity.getId();
        }
    }

    /**
     * 根据ID获取表单字典
     *
     * @param id 表单字典ID
     * @return 表单字典对象
     */
    public FormDict getById(Long id) {
        return baseMapper.selectById(id);
    }

    /**
     * 删除表单字典(软删除)
     *
     * @param id 表单字典ID
     * @return 删除结果
     */
    @Transactional
    public int delete(Long id) {
        FormDict dict = getById(id);
        if (dict == null) {
            return 0;
        }
        //级联删除
        int dCount = formFieldDictService.deleteByConfigType(dict.getCode());
        log.info("级联删除字典数量: {} {}", dict.getCode(), dCount);

        FormDict entity = new FormDict();
        entity.setId(id);
        entity.setDeleted(1);
        entity.setUpdatedBy(LoginHelper.getUserId());
        entity.setUpdateTime(new Date());
        return baseMapper.updateById(entity);
    }

    /**
     * 获取表单字典列表
     *
     * @param name 表单字典名称
     * @return 表单字典列表
     */
    public List<FormDict> listByName(String name) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getDeleted, 0);
        if (name != null && !name.isEmpty()) {
            queryWrapper.likeRight(FormDict::getName, name);
        }
        return baseMapper.selectList(queryWrapper);
    }

    /**
     * 获取表单字典列表（分页）
     *
     * @param name        表单字典名称
     * @param code        表单字典编码
     * @param currentPage 当前页码
     * @param numPerPage  每页数量
     * @return 分页结果
     */
    public IPage<FormDict> listByNameAndCode(String name, String code, Integer currentPage, Integer numPerPage) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getDeleted, 0)
            .orderByDesc(FormDict::getId);

        if (StrUtil.isNotBlank(name)) {
            queryWrapper.like(FormDict::getName, name);
        }

        if (StrUtil.isNotBlank(code)) {
            queryWrapper.like(FormDict::getCode, code);
        }

        Page<FormDict> page = new Page<>(currentPage, numPerPage);
        Page<FormDict> result = baseMapper.selectPage(page, queryWrapper);
        return result;
    }

    /**
     * 根据编码获取表单字典count
     *
     * @param code  表单字典编码
     * @param notId notId
     * @return 表单字典对象
     */
    private long countByCode(String code, Long notId) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getCode, code)
            .eq(FormDict::getDeleted, 0);
        if (notId != null) {
            queryWrapper.ne(FormDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    private long countByName(String name, Long notId) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .eq(FormDict::getName, name)
            .eq(FormDict::getDeleted, 0);
        if (notId != null) {
            queryWrapper.ne(FormDict::getId, notId);
        }
        return baseMapper.selectCount(queryWrapper);
    }

    public List<FormDict> list(List<String> configTypes) {
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .in(FormDict::getCode, configTypes)
            .eq(FormDict::getDeleted, 0);
        return baseMapper.selectList(queryWrapper);
    }

    @Transactional
    public int create(List<FormDict> dicts) {
        for (FormDict dict : dicts) {
            dict.setId(null);
        }
        return saveBatch(dicts) ? dicts.size() : 0;
    }

    /**
     * 获取 codes 中，不在当前租户中表单字典中的 code
     *
     * @param codes codes
     * @return code
     */
    public Set<String> getNotExistConfigCode(Set<String> codes) {
        if (codes == null || codes.isEmpty()) {
            return new HashSet<>();
        }
        LambdaQueryWrapper<FormDict> queryWrapper = new LambdaQueryWrapper<FormDict>()
            .in(FormDict::getCode, new ArrayList<>(codes))
            .eq(FormDict::getDeleted, 0);
        List<FormDict> list = baseMapper.selectList(queryWrapper);
        if (list.isEmpty()) {
            return codes;
        }
        Set<String> notExistCodes = new HashSet<>();
        Set<String> existCodes = list.stream().map(FormDict::getCode).collect(Collectors.toSet());
        for (String code : codes) {
            if (!existCodes.contains(code)) {
                notExistCodes.add(code);
            }
        }
        return notExistCodes;
    }


    /**
     * 导出字典数据为JSON
     *
     * @param configTypes 字典类型集合
     * @return 包含字典数据的响应
     */
    public List<FormDictVO> exportDicts(List<String> configTypes) {
        if (configTypes == null || configTypes.isEmpty()) {
            return Collections.emptyList();
        }

        // 获取字典基本信息
        List<FormDict> formDicts = list(configTypes);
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
            query.setAllStatus(true); // 返回全部状态
            Map<String, FormFieldDictQ> q = new HashMap<>();
            q.put(formDict.getCode(), query);

            Map<String, List<FormFieldDictVO>> dictData = formFieldDictService.get(q);
            List<FormFieldDictVO> dictItems = dictData.get(formDict.getCode());
            dictVO.setItems(dictItems != null ? dictItems : new ArrayList<>());

            result.add(dictVO);
        }
        return result;
    }

    /**
     * 导入字典数据
     *
     * @param formDictImportDTOs 导入的字典数据列表
     * @return 导入结果，包括忽略的字典信息
     */
    @Transactional
    public Map<String, Object> importDicts(List<FormDictImportDTO> formDictImportDTOs) {
        Map<String, Object> result = new HashMap<>();

        if (formDictImportDTOs == null || formDictImportDTOs.isEmpty()) {
            result.put("success", false);
            result.put("message", "导入数据为空");
            return result;
        }
        // 收集所有要导入的字典类型
        Set<String> importConfigTypes = formDictImportDTOs.stream()
            .filter(item -> item != null && item.getCode() != null && item.getName() != null)
            .map(FormDictImportDTO::getCode)
            .collect(Collectors.toSet());

        // 检查要导入的字典类型是否已存在
        importConfigTypes = getNotExistConfigCode(importConfigTypes);
        // 导入不存在的字典类型
        List<String> importedConfigTypes = new ArrayList<>();
        List<String> ignoredConfigTypes = new ArrayList<>();
        for (FormDictImportDTO dict : formDictImportDTOs) {
            if (dict == null) {
                continue;
            }
            if (importConfigTypes.contains(dict.getCode())) {
                importedConfigTypes.add(dict.getCode());
                // 字典类型不存在，可以创建
                FormDictDTO dto = new FormDictDTO();
                dto.setName(dict.getName());
                dto.setCode(dict.getCode());
                dto.setRemarks(dict.getRemarks());
                // 导入字典项
                createOrUpdate(dto);

                List<FormFieldDictImportDTO> itemsToImport = dict.getItems();
                if (itemsToImport != null && !itemsToImport.isEmpty()) {
                    importFormFieldDicts(itemsToImport, dict.getCode(), null);
                }
            } else {
                // 字典类型已存在，跳过
                ignoredConfigTypes.add(dict.getCode() + " (因字典类型已存在而忽略)");
            }
        }
        // 构建返回结果
        result.put("success", true);
        result.put("message", "字典数据导入完成");
        result.put("importedConfigTypes", importedConfigTypes);
        result.put("ignoredConfigTypes", ignoredConfigTypes);
        return result;
    }

    /**
     * 导入字典项数据
     *
     * @param itemsToImport 要导入的字典项列表
     * @param configType    字典类型
     * @param parentId      父节点ID
     */
    private void importFormFieldDicts(List<FormFieldDictImportDTO> itemsToImport, String configType, Long parentId) {
        if (itemsToImport == null || itemsToImport.isEmpty()) return;
        for (FormFieldDictImportDTO item : itemsToImport) {
            item.setConfigType(configType);
            Long newItemId = formFieldDictService.importCreate(item, parentId);
            // 递归处理子节点
            if (item.getChildren() != null && !item.getChildren().isEmpty()) {
                importFormFieldDicts(item.getChildren(), configType, newItemId);
            }
        }
    }
}
