package org.dromara.workflow.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.event.ProcessCreateTaskEvent;
import org.dromara.common.core.domain.event.ProcessDeleteEvent;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.service.WorkflowService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.workflow.domain.DynamicFormDefinition;
import org.dromara.workflow.domain.DynamicFormInstance;
import org.dromara.workflow.domain.bo.DynamicFormInstanceBo;
import org.dromara.workflow.domain.vo.DynamicFormInstanceVo;
import org.dromara.workflow.mapper.DynamicFormDefinitionMapper;
import org.dromara.workflow.mapper.DynamicFormInstanceMapper;
import org.dromara.workflow.service.IDynamicFormInstanceService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 表单实例Service业务层处理
 *
 * @author Yann
 * @date 2025-05-10
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class DynamicFormInstanceServiceImpl implements IDynamicFormInstanceService {

    private final DynamicFormInstanceMapper baseMapper;

    private final DynamicFormDefinitionMapper definitionMapper;

    private final WorkflowService workflowService;

    /**
     * 查询表单实例
     *
     * @param id 主键
     * @return 表单实例
     */
    @Override
    public DynamicFormInstanceVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询表单实例列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 表单实例分页列表
     */
    @Override
    public TableDataInfo<DynamicFormInstanceVo> queryPageList(DynamicFormInstanceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DynamicFormInstance> lqw = buildQueryWrapper(bo);
        Page<DynamicFormInstanceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(item -> {
            DynamicFormDefinition dynamicFormDefinition = definitionMapper.selectById(item.getDefinitionId());
            if (dynamicFormDefinition != null) {
                item.setFormName(dynamicFormDefinition.getFormName());
            }
        });
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的表单实例列表
     *
     * @param bo 查询条件
     * @return 表单实例列表
     */
    @Override
    public List<DynamicFormInstanceVo> queryList(DynamicFormInstanceBo bo) {
        LambdaQueryWrapper<DynamicFormInstance> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DynamicFormInstance> buildQueryWrapper(DynamicFormInstanceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DynamicFormInstance> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(DynamicFormInstance::getId);
        lqw.eq(bo.getDefinitionId() != null, DynamicFormInstance::getDefinitionId, bo.getDefinitionId());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DynamicFormInstance::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增表单实例
     *
     * @param bo 表单实例
     * @return 是否新增成功
     */
    @Override
    public DynamicFormInstanceVo insertByBo(DynamicFormInstanceBo bo) {
        DynamicFormInstance add = MapstructUtils.convert(bo, DynamicFormInstance.class);
        validEntityBeforeSave(add);
        if (StringUtils.isBlank(add.getStatus())) {
            add.setStatus(BusinessStatusEnum.DRAFT.getStatus());
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return MapstructUtils.convert(add, DynamicFormInstanceVo.class);
    }

    /**
     * 修改表单实例
     *
     * @param bo 表单实例
     * @return 是否修改成功
     */
    @Override
    public DynamicFormInstanceVo updateByBo(DynamicFormInstanceBo bo) {
        DynamicFormInstance update = MapstructUtils.convert(bo, DynamicFormInstance.class);
        validEntityBeforeSave(update);
        boolean flag = baseMapper.updateById(update) > 0;
        if (flag) {

        }
        return MapstructUtils.convert(update, DynamicFormInstanceVo.class);
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DynamicFormInstance entity){
        // 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除表单实例信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        workflowService.deleteInstance((List<Long>) ids);
        return baseMapper.deleteByIds(ids) > 0;
    }


    // ==================== 流程流转需要
    /**
     * 总体流程监听(例如: 草稿，撤销，退回，作废，终止，已完成，单任务完成等)
     * 正常使用只需#processEvent.flowCode=='leave1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processEvent 参数
     */
    @EventListener(condition = "#processEvent.flowCode.startsWith('dyn_form_')")
    public void processHandler(ProcessEvent processEvent) {
        log.debug("当前任务执行了{}", processEvent.toString());
        // 获取业务数据
        DynamicFormInstance dynamicFormInstance = baseMapper.selectById(processEvent.getBusinessId());
        dynamicFormInstance.setStatus(processEvent.getStatus());
        // #TODO 用于例如审批附件 审批意见等 存储到业务表内 自行根据业务实现存储流程

        if (processEvent.getSubmit()) {
            dynamicFormInstance.setStatus(BusinessStatusEnum.WAITING.getStatus());
        }
        baseMapper.updateById(dynamicFormInstance);
    }

    /**
     * 执行任务创建监听
     * 示例：也可通过  @EventListener(condition = "#processCreateTaskEvent.flowCode=='leave1'")进行判断
     * 在方法中判断流程节点key
     * if ("xxx".equals(processCreateTaskEvent.getNodeCode())) {
     * //执行业务逻辑
     * }
     *
     * @param processCreateTaskEvent 参数
     */
    @EventListener(condition = "#processCreateTaskEvent.flowCode.startsWith('dyn_form_')")
    public void processCreateTaskHandler(ProcessCreateTaskEvent processCreateTaskEvent) {
        log.debug("当前任务创建了{}", processCreateTaskEvent.toString());
        DynamicFormInstance dynamicFormInstance = baseMapper.selectById(processCreateTaskEvent.getBusinessId());
        if (dynamicFormInstance != null) {
            dynamicFormInstance.setStatus(BusinessStatusEnum.WAITING.getStatus());
            baseMapper.updateById(dynamicFormInstance);
        }
    }

    /**
     * 监听删除流程事件
     * 正常使用只需#processDeleteEvent.flowCode=='leave1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processDeleteEvent 参数
     */
    @EventListener(condition = "#processDeleteEvent.flowCode.startsWith('dyn_form_')")
    public void processDeleteHandler(ProcessDeleteEvent processDeleteEvent) {
        log.debug("监听删除流程事件，当前任务执行了{}", processDeleteEvent.toString());
        DynamicFormInstance dynamicFormInstance = baseMapper.selectById(processDeleteEvent.getBusinessId());
        if (dynamicFormInstance != null) {
            baseMapper.deleteById(dynamicFormInstance.getId());
        }
    }
}
