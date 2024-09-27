package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.vo.Sys2TenantApplicationVo;
import org.dromara.system.saas.domain.bo.Sys2TenantApplicationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户和应用关联Service接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
public interface ISys2TenantApplicationService {

    /**
     * 查询租户和应用关联
     *
     * @param tenantId 主键
     * @return 租户和应用关联
     */
    Sys2TenantApplicationVo queryById(Long tenantId);

    /**
     * 分页查询租户和应用关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 租户和应用关联分页列表
     */
    TableDataInfo<Sys2TenantApplicationVo> queryPageList(Sys2TenantApplicationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的租户和应用关联列表
     *
     * @param bo 查询条件
     * @return 租户和应用关联列表
     */
    List<Sys2TenantApplicationVo> queryList(Sys2TenantApplicationBo bo);

    /**
     * 新增租户和应用关联
     *
     * @param bo 租户和应用关联
     * @return 是否新增成功
     */
    Boolean insertByBo(Sys2TenantApplicationBo bo);

    /**
     * 修改租户和应用关联
     *
     * @param bo 租户和应用关联
     * @return 是否修改成功
     */
    Boolean updateByBo(Sys2TenantApplicationBo bo);

    /**
     * 校验并批量删除租户和应用关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
