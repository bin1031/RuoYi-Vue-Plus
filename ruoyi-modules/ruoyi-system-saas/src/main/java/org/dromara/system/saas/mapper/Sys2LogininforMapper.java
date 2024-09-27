package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2Logininfor;
import org.dromara.system.saas.domain.vo.Sys2LogininforVo;

/**
 * 系统访问日志情况信息 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2LogininforMapper extends BaseMapperPlus<Sys2Logininfor, Sys2LogininforVo> {

}
