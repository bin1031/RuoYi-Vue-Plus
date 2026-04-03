package org.dromara.system.saas.domain.convert;

import io.github.linpeilie.BaseMapper;
import org.dromara.system.saas.api.domain.bo.RemoteOperLogBo;
import org.dromara.system.saas.domain.bo.SysSaasOperLogBo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 操作日志转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysSaasOperLogBoConvert extends BaseMapper<RemoteOperLogBo, SysSaasOperLogBo> {

    /**
     * RemoteOperLogBoToSysOperLogBo
     *
     * @param remoteOperLogBo 待转换对象
     * @return 转换后对象
     */
    @Mapping(target = "businessTypes", ignore = true)
    SysSaasOperLogBo convert(RemoteOperLogBo remoteOperLogBo);
}
