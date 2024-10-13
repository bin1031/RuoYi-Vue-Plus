package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2Social;
import org.dromara.system.saas.domain.vo.Sys2SocialVo;

/**
 * 社会化关系Mapper接口
 *
 * @author thiszhc
 */
@Mapper
public interface Sys2SocialMapper extends BaseMapperPlus<Sys2Social, Sys2SocialVo> {

}
