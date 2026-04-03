package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.SysSaasClient;
import org.dromara.system.saas.domain.vo.SysSaasClientVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 授权管理Mapper接口
 *
 * @author Michelle.Chung
 * @date 2023-05-15
 */
@Mapper
public interface SysSaasClientMapper extends BaseMapperPlus<SysSaasClient, SysSaasClientVo> {

}
