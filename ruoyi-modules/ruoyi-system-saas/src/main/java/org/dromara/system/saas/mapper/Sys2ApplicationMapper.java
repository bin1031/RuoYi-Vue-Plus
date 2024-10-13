package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.Sys2Application;
import org.dromara.system.saas.domain.vo.Sys2ApplicationVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 应用Mapper接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Mapper
public interface Sys2ApplicationMapper extends BaseMapperPlus<Sys2Application, Sys2ApplicationVo> {

}
