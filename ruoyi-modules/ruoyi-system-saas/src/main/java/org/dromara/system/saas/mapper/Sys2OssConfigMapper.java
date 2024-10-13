package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2OssConfig;
import org.dromara.system.saas.domain.vo.Sys2OssConfigVo;

/**
 * 对象存储配置Mapper接口
 *
 * @author Lion Li
 * @author 孤舟烟雨
 * @date 2021-08-13
 */
@Mapper
public interface Sys2OssConfigMapper extends BaseMapperPlus<Sys2OssConfig, Sys2OssConfigVo> {

}
