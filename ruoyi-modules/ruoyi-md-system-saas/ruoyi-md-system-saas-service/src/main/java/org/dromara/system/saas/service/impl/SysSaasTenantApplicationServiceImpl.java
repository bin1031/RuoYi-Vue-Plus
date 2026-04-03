package org.dromara.system.saas.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.saas.domain.SysSaasTenantApplication;
import org.dromara.system.saas.domain.bo.SysSaasTenantApplicationBo;
import org.dromara.system.saas.domain.vo.SysSaasTenantApplicationVo;
import org.dromara.system.saas.mapper.SysSaasTenantApplicationMapper;
import org.dromara.system.saas.service.ISysSaasTenantApplicationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 租户和应用关联Service业务层处理
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@RequiredArgsConstructor
@Service
public class SysSaasTenantApplicationServiceImpl implements ISysSaasTenantApplicationService {

    private final SysSaasTenantApplicationMapper baseMapper;

    /**
     * 查询租户和应用关联
     *
     * @param tenantId 主键
     * @return 租户和应用关联
     */
    @Override
    public SysSaasTenantApplicationVo queryById(Long tenantId){
        return baseMapper.selectVoById(tenantId);
    }

    /**
     * 分页查询租户和应用关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 租户和应用关联分页列表
     */
    @Override
    public TableDataInfo<SysSaasTenantApplicationVo> queryPageList(SysSaasTenantApplicationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysSaasTenantApplication> lqw = buildQueryWrapper(bo);
        Page<SysSaasTenantApplicationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的租户和应用关联列表
     *
     * @param bo 查询条件
     * @return 租户和应用关联列表
     */
    @Override
    public List<SysSaasTenantApplicationVo> queryList(SysSaasTenantApplicationBo bo) {
        LambdaQueryWrapper<SysSaasTenantApplication> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysSaasTenantApplication> buildQueryWrapper(SysSaasTenantApplicationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysSaasTenantApplication> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增租户和应用关联
     *
     * @param bo 租户和应用关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysSaasTenantApplicationBo bo) {
        SysSaasTenantApplication add = MapstructUtils.convert(bo, SysSaasTenantApplication.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setTenantId(add.getTenantId());
        }
        return flag;
    }

    /**
     * 修改租户和应用关联
     *
     * @param bo 租户和应用关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysSaasTenantApplicationBo bo) {
        SysSaasTenantApplication update = MapstructUtils.convert(bo, SysSaasTenantApplication.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysSaasTenantApplication entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除租户和应用关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
