package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasApplication;
import org.dromara.system.saas.domain.vo.SysSaasApplicationVo;

/**
 * 应用Mapper接口
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@Mapper
public interface SysSaasApplicationMapper extends BaseMapperPlus<SysSaasApplication, SysSaasApplicationVo> {

}
