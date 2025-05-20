package org.dromara.workflow.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.workflow.domain.bo.DynamicFormDefinitionBo;
import org.dromara.workflow.domain.vo.DynamicFormDefinitionVo;
import org.dromara.workflow.domain.DynamicFormDefinition;
import org.dromara.workflow.mapper.DynamicFormDefinitionMapper;
import org.dromara.workflow.service.IDynamicFormDefinitionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 表单定义Service业务层处理
 *
 * @author Yann
 * @date 2025-05-10
 */
@RequiredArgsConstructor
@Service
public class DynamicFormDefinitionServiceImpl implements IDynamicFormDefinitionService {

    private final DynamicFormDefinitionMapper baseMapper;

    private static final String FORM_KEY_PREFIX = "dyn_form_";

    /**
     * 查询表单定义
     *
     * @param id 主键
     * @return 表单定义
     */
    @Override
    public DynamicFormDefinitionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询表单定义列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 表单定义分页列表
     */
    @Override
    public TableDataInfo<DynamicFormDefinitionVo> queryPageList(DynamicFormDefinitionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DynamicFormDefinition> lqw = buildQueryWrapper(bo);
        Page<DynamicFormDefinitionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的表单定义列表
     *
     * @param bo 查询条件
     * @return 表单定义列表
     */
    @Override
    public List<DynamicFormDefinitionVo> queryList(DynamicFormDefinitionBo bo) {
        LambdaQueryWrapper<DynamicFormDefinition> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DynamicFormDefinition> buildQueryWrapper(DynamicFormDefinitionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DynamicFormDefinition> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(DynamicFormDefinition::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getFormKey()), DynamicFormDefinition::getFormKey, bo.getFormKey());
        lqw.like(StringUtils.isNotBlank(bo.getFormName()), DynamicFormDefinition::getFormName, bo.getFormName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DynamicFormDefinition::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增表单定义
     *
     * @param bo 表单定义
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DynamicFormDefinitionBo bo) {
        DynamicFormDefinition add = MapstructUtils.convert(bo, DynamicFormDefinition.class);
        validEntityBeforeSave(add);
        // 增加标识前缀
        add.setFormKey(FORM_KEY_PREFIX + add.getFormKey());
        add.setVersion(1L);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改表单定义
     *
     * @param bo 表单定义
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DynamicFormDefinitionBo bo) {
        DynamicFormDefinition update = MapstructUtils.convert(bo, DynamicFormDefinition.class);
        validEntityBeforeSave(update);
        // 增加前缀
        update.setFormKey(FORM_KEY_PREFIX + update.getFormKey());
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean updateFormSchema(DynamicFormDefinitionBo bo) {
        return baseMapper.update(new LambdaUpdateWrapper<DynamicFormDefinition>()
            .set(DynamicFormDefinition::getFormSchema, bo.getFormSchema())
            .set(DynamicFormDefinition::getVersion, bo.getVersion() + 1)
            .eq(DynamicFormDefinition::getId, bo.getId())) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DynamicFormDefinition entity){
        // 做一些数据校验,如唯一约束
        LambdaQueryWrapper<DynamicFormDefinition> wrapper = new LambdaQueryWrapper<DynamicFormDefinition>()
            .eq(DynamicFormDefinition::getFormKey, entity.getFormKey())
            .ne(entity.getId() != null, DynamicFormDefinition::getId, entity.getId());
        if (baseMapper.exists(wrapper)) {
            throw new ServiceException("表单标识重复，请检查！");
        }
    }

    /**
     * 校验并批量删除表单定义信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验

        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 变更状态
     * @param id 主键
     * @param status 状态
     * @return 是否成功
     */
    @Override
    public Boolean changeStatus(Long id, String status) {
        return baseMapper.update(new LambdaUpdateWrapper<DynamicFormDefinition>()
            .set(DynamicFormDefinition::getStatus, status)
            .eq(DynamicFormDefinition::getId, id)) > 0;
    }
}
