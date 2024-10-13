package org.dromara.system.saas.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.bo.Sys2TenantPackageBo;
import org.dromara.system.saas.domain.vo.Sys2TenantPackageVo;

import java.util.Collection;
import java.util.List;

/**
 * 租户套餐Service接口
 *
 * @author Michelle.Chung
 */
public interface ISys2TenantPackageService {

    /**
     * 查询租户套餐
     */
    Sys2TenantPackageVo queryById(Long packageId);

    /**
     * 查询租户套餐列表
     */
    TableDataInfo<Sys2TenantPackageVo> queryPageList(Sys2TenantPackageBo bo, PageQuery pageQuery);

    /**
     * 查询租户套餐已启用列表
     */
    List<Sys2TenantPackageVo> selectList();

    /**
     * 查询租户套餐列表
     */
    List<Sys2TenantPackageVo> queryList(Sys2TenantPackageBo bo);

    /**
     * 新增租户套餐
     */
    Boolean insertByBo(Sys2TenantPackageBo bo);

    /**
     * 修改租户套餐
     */
    Boolean updateByBo(Sys2TenantPackageBo bo);

    /**
     * 校验套餐名称是否唯一
     */
    boolean checkPackageNameUnique(Sys2TenantPackageBo bo);

    /**
     * 修改套餐状态
     */
    int updatePackageStatus(Sys2TenantPackageBo bo);

    /**
     * 校验并批量删除租户套餐信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
