package org.dromara.system.saas.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.TenantConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.Sys2Tenant;
import org.dromara.system.saas.domain.Sys2TenantPackage;
import org.dromara.system.saas.domain.bo.Sys2TenantPackageBo;
import org.dromara.system.saas.domain.vo.Sys2TenantPackageVo;
import org.dromara.system.saas.mapper.Sys2TenantMapper;
import org.dromara.system.saas.mapper.Sys2TenantPackageMapper;
import org.dromara.system.saas.service.ISys2TenantPackageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * 租户套餐Service业务层处理
 *
 * @author Michelle.Chung
 */
@RequiredArgsConstructor
@Service
public class Sys2TenantPackageServiceImpl implements ISys2TenantPackageService {

    private final Sys2TenantPackageMapper baseMapper;
    private final Sys2TenantMapper tenantMapper;

    /**
     * 查询租户套餐
     */
    @Override
    public Sys2TenantPackageVo queryById(Long packageId){
        return baseMapper.selectVoById(packageId);
    }

    /**
     * 查询租户套餐列表
     */
    @Override
    public TableDataInfo<Sys2TenantPackageVo> queryPageList(Sys2TenantPackageBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Sys2TenantPackage> lqw = buildQueryWrapper(bo);
        Page<Sys2TenantPackageVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<Sys2TenantPackageVo> selectList() {
        return baseMapper.selectVoList(new LambdaQueryWrapper<Sys2TenantPackage>()
                .eq(Sys2TenantPackage::getStatus, TenantConstants.NORMAL));
    }

    /**
     * 查询租户套餐列表
     */
    @Override
    public List<Sys2TenantPackageVo> queryList(Sys2TenantPackageBo bo) {
        LambdaQueryWrapper<Sys2TenantPackage> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Sys2TenantPackage> buildQueryWrapper(Sys2TenantPackageBo bo) {
        LambdaQueryWrapper<Sys2TenantPackage> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getPackageName()), Sys2TenantPackage::getPackageName, bo.getPackageName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Sys2TenantPackage::getStatus, bo.getStatus());
        lqw.orderByAsc(Sys2TenantPackage::getPackageId);
        return lqw;
    }

    /**
     * 新增租户套餐
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(Sys2TenantPackageBo bo) {
        Sys2TenantPackage add = MapstructUtils.convert(bo, Sys2TenantPackage.class);
        // 保存菜单id
        List<Long> menuIds = Arrays.asList(bo.getMenuIds());
        if (CollUtil.isNotEmpty(menuIds)) {
            add.setMenuIds(StringUtils.join(menuIds, ", "));
        } else {
            add.setMenuIds("");
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPackageId(add.getPackageId());
        }
        return flag;
    }

    /**
     * 修改租户套餐
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(Sys2TenantPackageBo bo) {
        Sys2TenantPackage update = MapstructUtils.convert(bo, Sys2TenantPackage.class);
        // 保存菜单id
        List<Long> menuIds = Arrays.asList(bo.getMenuIds());
        if (CollUtil.isNotEmpty(menuIds)) {
            update.setMenuIds(StringUtils.join(menuIds, ", "));
        } else {
            update.setMenuIds("");
        }
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 校验套餐名称是否唯一
     */
    @Override
    public boolean checkPackageNameUnique(Sys2TenantPackageBo bo) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<Sys2TenantPackage>()
            .eq(Sys2TenantPackage::getPackageName, bo.getPackageName())
            .ne(ObjectUtil.isNotNull(bo.getPackageId()), Sys2TenantPackage::getPackageId, bo.getPackageId()));
        return !exist;
    }

    /**
     * 修改套餐状态
     *
     * @param bo 套餐信息
     * @return 结果
     */
    @Override
    public int updatePackageStatus(Sys2TenantPackageBo bo) {
        Sys2TenantPackage tenantPackage = MapstructUtils.convert(bo, Sys2TenantPackage.class);
        return baseMapper.updateById(tenantPackage);
    }

    /**
     * 批量删除租户套餐
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            boolean exists = tenantMapper.exists(new LambdaQueryWrapper<Sys2Tenant>().in(Sys2Tenant::getPackageId, ids));
            if (exists) {
                throw new ServiceException("租户套餐已被使用");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
