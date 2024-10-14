package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.SysTenantApplication;
import org.dromara.system.domain.vo.SysTenantApplicationVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 租户和应用关联Mapper接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Mapper
public interface SysTenantApplicationMapper extends BaseMapperPlus<SysTenantApplication, SysTenantApplicationVo> {

}
