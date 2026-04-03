package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.bo.SysSaasSocialBo;
import org.dromara.system.saas.domain.vo.SysSaasSocialVo;

import java.util.List;

/**
 * 社会化关系Service接口
 *
 * @author thiszhc
 */
public interface ISysSaasSocialService {


    /**
     * 查询社会化关系
     */
    SysSaasSocialVo queryById(String id);

    /**
     * 查询社会化关系列表
     */
    List<SysSaasSocialVo> queryList(SysSaasSocialBo bo);

    /**
     * 查询社会化关系列表
     */
    List<SysSaasSocialVo> queryListByUserId(Long userId);

    /**
     * 新增授权关系
     */
    Boolean insertByBo(SysSaasSocialBo bo);

    /**
     * 更新社会化关系
     */
    Boolean updateByBo(SysSaasSocialBo bo);

    /**
     * 删除社会化关系信息
     */
    Boolean deleteWithValidById(Long id);


    /**
     * 根据 authId 查询
     */
    List<SysSaasSocialVo> selectByAuthId(String authId);


}
