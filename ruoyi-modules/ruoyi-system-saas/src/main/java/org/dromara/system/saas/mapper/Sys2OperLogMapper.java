package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2OperLog;
import org.dromara.system.saas.domain.vo.Sys2OperLogVo;

/**
 * 操作日志 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2OperLogMapper extends BaseMapperPlus<Sys2OperLog, Sys2OperLogVo> {

}
