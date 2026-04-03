package org.dromara.system.saas.domain.convert;

import io.github.linpeilie.BaseMapper;
import org.dromara.system.saas.api.domain.bo.RemoteLogininforBo;
import org.dromara.system.saas.domain.bo.SysSaasLogininforBo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 登录日志转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysSaasLogininforBoConvert extends BaseMapper<RemoteLogininforBo, SysSaasLogininforBo> {

}
