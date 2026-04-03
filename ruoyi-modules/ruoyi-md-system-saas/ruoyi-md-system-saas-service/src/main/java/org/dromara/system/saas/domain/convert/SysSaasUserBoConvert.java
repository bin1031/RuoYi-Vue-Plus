package org.dromara.system.saas.domain.convert;

import io.github.linpeilie.BaseMapper;
import org.dromara.system.saas.api.domain.bo.RemoteUserBo;
import org.dromara.system.saas.domain.bo.SysSaasUserBo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 用户信息转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysSaasUserBoConvert extends BaseMapper<RemoteUserBo, SysSaasUserBo> {

    /**
     * RemoteUserBoToSysUserBo
     *
     * @param remoteUserBo 待转换对象
     * @return 转换后对象
     */
    @Mapping(target = "roleIds", ignore = true)
    @Mapping(target = "postIds", ignore = true)
    SysSaasUserBo convert(RemoteUserBo remoteUserBo);
}
