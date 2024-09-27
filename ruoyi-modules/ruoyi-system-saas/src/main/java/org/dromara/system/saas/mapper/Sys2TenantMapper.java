package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.Sys2Tenant;
import org.dromara.system.saas.domain.vo.Sys2TenantVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 租户Mapper接口
 *
 * @author Michelle.Chung
 */
@Mapper
public interface Sys2TenantMapper extends BaseMapperPlus<Sys2Tenant, Sys2TenantVo> {

}
