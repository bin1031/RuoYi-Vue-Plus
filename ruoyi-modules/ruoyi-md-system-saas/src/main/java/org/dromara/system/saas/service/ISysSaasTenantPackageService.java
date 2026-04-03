package org.dromara.system.saas.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.bo.SysSaasTenantPackageBo;
import org.dromara.system.saas.domain.vo.SysSaasTenantPackageVo;

import java.util.Collection;
import java.util.List;

/**
 * 租户套餐Service接口
 *
 * @author Michelle.Chung
 */
public interface ISysSaasTenantPackageService {

    /**
     * 查询租户套餐
     */
    SysSaasTenantPackageVo queryById(Long packageId);

    /**
     * 查询租户套餐列表
     */
    TableDataInfo<SysSaasTenantPackageVo> queryPageList(SysSaasTenantPackageBo bo, PageQuery pageQuery);

    /**
     * 查询租户套餐已启用列表
     */
    List<SysSaasTenantPackageVo> selectList();

    /**
     * 查询租户套餐列表
     */
    List<SysSaasTenantPackageVo> queryList(SysSaasTenantPackageBo bo);

    /**
     * 新增租户套餐
     */
    Boolean insertByBo(SysSaasTenantPackageBo bo);

    /**
     * 修改租户套餐
     */
    Boolean updateByBo(SysSaasTenantPackageBo bo);

    /**
     * 校验套餐名称是否唯一
     */
    boolean checkPackageNameUnique(SysSaasTenantPackageBo bo);

    /**
     * 修改套餐状态
     */
    int updatePackageStatus(SysSaasTenantPackageBo bo);

    /**
     * 校验并批量删除租户套餐信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
