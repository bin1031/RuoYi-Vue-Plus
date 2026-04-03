package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.SysSaasTenant;
import org.dromara.system.saas.domain.vo.SysSaasTenantVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 租户Mapper接口
 *
 * @author Michelle.Chung
 */
@Mapper
public interface SysSaasTenantMapper extends BaseMapperPlus<SysSaasTenant, SysSaasTenantVo> {

}
