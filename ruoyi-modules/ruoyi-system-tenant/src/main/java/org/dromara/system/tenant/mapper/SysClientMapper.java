package org.dromara.system.tenant.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.tenant.domain.SysClient;
import org.dromara.system.tenant.domain.vo.SysClientVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 授权管理Mapper接口
 *
 * @author Michelle.Chung
 * @date 2023-05-15
 */
@Mapper
public interface SysClientMapper extends BaseMapperPlus<SysClient, SysClientVo> {

}
