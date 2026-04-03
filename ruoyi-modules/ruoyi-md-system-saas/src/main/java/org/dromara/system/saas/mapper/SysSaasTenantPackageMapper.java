package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasTenantPackage;
import org.dromara.system.saas.domain.vo.SysSaasTenantPackageVo;

/**
 * 租户套餐Mapper接口
 *
 * @author Michelle.Chung
 */
@Mapper
public interface SysSaasTenantPackageMapper extends BaseMapperPlus<SysSaasTenantPackage, SysSaasTenantPackageVo> {

}
