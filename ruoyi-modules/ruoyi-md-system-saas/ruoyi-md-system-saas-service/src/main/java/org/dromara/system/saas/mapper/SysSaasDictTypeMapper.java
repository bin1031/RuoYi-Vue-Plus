package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.saas.domain.SysSaasDictType;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.vo.SysSaasDictTypeVo;

/**
 * 字典表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasDictTypeMapper extends BaseMapperPlus<SysSaasDictType, SysSaasDictTypeVo> {

}
