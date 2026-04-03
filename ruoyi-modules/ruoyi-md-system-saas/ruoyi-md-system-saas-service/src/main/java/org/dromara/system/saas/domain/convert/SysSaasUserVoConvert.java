package org.dromara.system.saas.domain.convert;

import io.github.linpeilie.BaseMapper;
import org.dromara.system.saas.api.domain.vo.RemoteUserVo;
import org.dromara.system.saas.domain.vo.SysSaasUserVo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 租户转换器
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysSaasUserVoConvert extends BaseMapper<SysSaasUserVo, RemoteUserVo> {

}
