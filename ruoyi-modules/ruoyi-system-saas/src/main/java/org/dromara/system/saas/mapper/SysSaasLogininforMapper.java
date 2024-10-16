package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasLogininfor;
import org.dromara.system.saas.domain.vo.SysSaasLogininforVo;

/**
 * 系统访问日志情况信息 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasLogininforMapper extends BaseMapperPlus<SysSaasLogininfor, SysSaasLogininforVo> {

}
