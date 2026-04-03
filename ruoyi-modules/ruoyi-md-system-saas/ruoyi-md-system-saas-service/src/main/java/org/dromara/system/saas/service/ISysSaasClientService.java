package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.bo.SysSaasClientBo;
import org.dromara.system.saas.domain.vo.SysSaasClientVo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 客户端管理Service接口
 *
 * @author Michelle.Chung
 * @date 2023-06-18
 */
public interface ISysSaasClientService {

    /**
     * 查询客户端管理
     */
    SysSaasClientVo queryById(Long id);

    /**
     * 查询客户端信息基于客户端id
     */
    SysSaasClientVo queryByClientId(String clientId);

    /**
     * 查询客户端管理列表
     */
    TableDataInfo<SysSaasClientVo> queryPageList(SysSaasClientBo bo, PageQuery pageQuery);

    /**
     * 查询客户端管理列表
     */
    List<SysSaasClientVo> queryList(SysSaasClientBo bo);

    /**
     * 新增客户端管理
     */
    Boolean insertByBo(SysSaasClientBo bo);

    /**
     * 修改客户端管理
     */
    Boolean updateByBo(SysSaasClientBo bo);

    /**
     * 修改状态
     */
    int updateUserStatus(String clientId, String status);

    /**
     * 校验并批量删除客户端管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
