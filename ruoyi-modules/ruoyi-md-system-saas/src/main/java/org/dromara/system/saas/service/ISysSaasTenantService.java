package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.vo.SysSaasTenantVo;
import org.dromara.system.saas.domain.bo.SysSaasTenantBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户Service接口
 *
 * @author Michelle.Chung
 */
public interface ISysSaasTenantService {

    /**
     * 查询租户
     */
    SysSaasTenantVo queryById(Long id);

    /**
     * 基于租户ID查询租户
     */
    SysSaasTenantVo queryByTenantId(String tenantId);

    /**
     * 查询租户列表
     */
    TableDataInfo<SysSaasTenantVo> queryPageList(SysSaasTenantBo bo, PageQuery pageQuery);

    /**
     * 查询租户列表
     */
    List<SysSaasTenantVo> queryList(SysSaasTenantBo bo);

    /**
     * 新增租户
     */
    Boolean insertByBo(SysSaasTenantBo bo);

    /**
     * 修改租户
     */
    Boolean updateByBo(SysSaasTenantBo bo);

    /**
     * 修改租户状态
     */
    int updateTenantStatus(SysSaasTenantBo bo);

    /**
     * 校验租户是否允许操作
     */
    void checkTenantAllowed(String tenantId);

    /**
     * 校验并批量删除租户信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 校验企业名称是否唯一
     */
    boolean checkCompanyNameUnique(SysSaasTenantBo bo);

    /**
     * 校验账号余额
     */
    boolean checkAccountBalance(String tenantId);

    /**
     * 校验有效期
     */
    boolean checkExpireTime(String tenantId);

    /**
     * 同步租户套餐
     */
    Boolean syncTenantPackage(String tenantId, Long packageId);
}
