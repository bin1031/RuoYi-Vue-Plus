package org.dromara.system.saas.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.saas.domain.Sys2TenantApplication;
import org.dromara.system.saas.domain.bo.Sys2TenantApplicationBo;
import org.dromara.system.saas.domain.vo.Sys2TenantApplicationVo;
import org.dromara.system.saas.mapper.Sys2TenantApplicationMapper;
import org.dromara.system.saas.service.ISys2TenantApplicationService;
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
public class Sys2TenantApplicationServiceImpl implements ISys2TenantApplicationService {

    private final Sys2TenantApplicationMapper baseMapper;

    /**
     * 查询租户和应用关联
     *
     * @param tenantId 主键
     * @return 租户和应用关联
     */
    @Override
    public Sys2TenantApplicationVo queryById(Long tenantId){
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
    public TableDataInfo<Sys2TenantApplicationVo> queryPageList(Sys2TenantApplicationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Sys2TenantApplication> lqw = buildQueryWrapper(bo);
        Page<Sys2TenantApplicationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的租户和应用关联列表
     *
     * @param bo 查询条件
     * @return 租户和应用关联列表
     */
    @Override
    public List<Sys2TenantApplicationVo> queryList(Sys2TenantApplicationBo bo) {
        LambdaQueryWrapper<Sys2TenantApplication> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Sys2TenantApplication> buildQueryWrapper(Sys2TenantApplicationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Sys2TenantApplication> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增租户和应用关联
     *
     * @param bo 租户和应用关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(Sys2TenantApplicationBo bo) {
        Sys2TenantApplication add = MapstructUtils.convert(bo, Sys2TenantApplication.class);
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
    public Boolean updateByBo(Sys2TenantApplicationBo bo) {
        Sys2TenantApplication update = MapstructUtils.convert(bo, Sys2TenantApplication.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Sys2TenantApplication entity){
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
