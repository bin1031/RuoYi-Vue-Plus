package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.bo.Sys2ClientBo;
import org.dromara.system.saas.domain.vo.Sys2ClientVo;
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
public interface ISys2ClientService {

    /**
     * 查询客户端管理
     */
    Sys2ClientVo queryById(Long id);

    /**
     * 查询客户端信息基于客户端id
     */
    Sys2ClientVo queryByClientId(String clientId);

    /**
     * 查询客户端管理列表
     */
    TableDataInfo<Sys2ClientVo> queryPageList(Sys2ClientBo bo, PageQuery pageQuery);

    /**
     * 查询客户端管理列表
     */
    List<Sys2ClientVo> queryList(Sys2ClientBo bo);

    /**
     * 新增客户端管理
     */
    Boolean insertByBo(Sys2ClientBo bo);

    /**
     * 修改客户端管理
     */
    Boolean updateByBo(Sys2ClientBo bo);

    /**
     * 修改状态
     */
    int updateUserStatus(String clientId, String status);

    /**
     * 校验并批量删除客户端管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
