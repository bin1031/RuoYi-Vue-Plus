package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.vo.Sys2TenantVo;
import org.dromara.system.saas.domain.bo.Sys2TenantBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户Service接口
 *
 * @author Michelle.Chung
 */
public interface ISys2TenantService {

    /**
     * 查询租户
     */
    Sys2TenantVo queryById(Long id);

    /**
     * 基于租户ID查询租户
     */
    Sys2TenantVo queryByTenantId(String tenantId);

    /**
     * 查询租户列表
     */
    TableDataInfo<Sys2TenantVo> queryPageList(Sys2TenantBo bo, PageQuery pageQuery);

    /**
     * 查询租户列表
     */
    List<Sys2TenantVo> queryList(Sys2TenantBo bo);

    /**
     * 新增租户
     */
    Boolean insertByBo(Sys2TenantBo bo);

    /**
     * 修改租户
     */
    Boolean updateByBo(Sys2TenantBo bo);

    /**
     * 修改租户状态
     */
    int updateTenantStatus(Sys2TenantBo bo);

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
    boolean checkCompanyNameUnique(Sys2TenantBo bo);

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
