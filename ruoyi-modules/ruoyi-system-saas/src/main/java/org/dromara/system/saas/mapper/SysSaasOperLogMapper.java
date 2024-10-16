package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasOperLog;
import org.dromara.system.saas.domain.vo.SysSaasOperLogVo;

/**
 * 操作日志 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasOperLogMapper extends BaseMapperPlus<SysSaasOperLog, SysSaasOperLogVo> {

}
