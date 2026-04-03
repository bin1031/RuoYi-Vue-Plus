package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasOss;
import org.dromara.system.saas.domain.vo.SysSaasOssVo;

/**
 * 文件上传 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasOssMapper extends BaseMapperPlus<SysSaasOss, SysSaasOssVo> {
}
