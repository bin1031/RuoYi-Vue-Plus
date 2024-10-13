package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.Sys2DictType;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.vo.Sys2DictTypeVo;

/**
 * 字典表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2DictTypeMapper extends BaseMapperPlus<Sys2DictType, Sys2DictTypeVo> {

}
