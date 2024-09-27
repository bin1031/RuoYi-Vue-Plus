package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2Oss;
import org.dromara.system.saas.domain.vo.Sys2OssVo;

/**
 * 文件上传 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2OssMapper extends BaseMapperPlus<Sys2Oss, Sys2OssVo> {
}
