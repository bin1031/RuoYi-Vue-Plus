package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasConfig;
import org.dromara.system.saas.domain.vo.SysSaasConfigVo;

/**
 * 参数配置 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasConfigMapper extends BaseMapperPlus<SysSaasConfig, SysSaasConfigVo> {

}
