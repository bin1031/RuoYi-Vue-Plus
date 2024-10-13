package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2TenantPackage;
import org.dromara.system.saas.domain.vo.Sys2TenantPackageVo;

/**
 * 租户套餐Mapper接口
 *
 * @author Michelle.Chung
 */
@Mapper
public interface Sys2TenantPackageMapper extends BaseMapperPlus<Sys2TenantPackage, Sys2TenantPackageVo> {

}
