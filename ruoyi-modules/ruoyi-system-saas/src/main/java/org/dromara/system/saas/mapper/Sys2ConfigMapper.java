package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2Config;
import org.dromara.system.saas.domain.vo.Sys2ConfigVo;

/**
 * 参数配置 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2ConfigMapper extends BaseMapperPlus<Sys2Config, Sys2ConfigVo> {

}
