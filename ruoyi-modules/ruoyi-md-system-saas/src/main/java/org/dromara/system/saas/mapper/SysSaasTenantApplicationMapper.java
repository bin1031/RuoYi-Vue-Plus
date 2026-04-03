package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.SysSaasTenantApplication;
import org.dromara.system.saas.domain.vo.SysSaasTenantApplicationVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 租户和应用关联Mapper接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Mapper
public interface SysSaasTenantApplicationMapper extends BaseMapperPlus<SysSaasTenantApplication, SysSaasTenantApplicationVo> {

}
