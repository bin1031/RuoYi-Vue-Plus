package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.bo.Sys2SocialBo;
import org.dromara.system.saas.domain.vo.Sys2SocialVo;

import java.util.List;

/**
 * 社会化关系Service接口
 *
 * @author thiszhc
 */
public interface ISys2SocialService {


    /**
     * 查询社会化关系
     */
    Sys2SocialVo queryById(String id);

    /**
     * 查询社会化关系列表
     */
    List<Sys2SocialVo> queryList(Sys2SocialBo bo);

    /**
     * 查询社会化关系列表
     */
    List<Sys2SocialVo> queryListByUserId(Long userId);

    /**
     * 新增授权关系
     */
    Boolean insertByBo(Sys2SocialBo bo);

    /**
     * 更新社会化关系
     */
    Boolean updateByBo(Sys2SocialBo bo);

    /**
     * 删除社会化关系信息
     */
    Boolean deleteWithValidById(Long id);


    /**
     * 根据 authId 查询
     */
    List<Sys2SocialVo> selectByAuthId(String authId);


}
