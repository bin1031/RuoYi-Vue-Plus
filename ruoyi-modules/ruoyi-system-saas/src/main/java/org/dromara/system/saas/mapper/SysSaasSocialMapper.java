package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasSocial;
import org.dromara.system.saas.domain.vo.SysSaasSocialVo;

/**
 * 社会化关系Mapper接口
 *
 * @author thiszhc
 */
@Mapper
public interface SysSaasSocialMapper extends BaseMapperPlus<SysSaasSocial, SysSaasSocialVo> {

}
