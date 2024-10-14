package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.SysApplication;
import org.dromara.system.domain.vo.SysApplicationVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 应用Mapper接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@Mapper
public interface SysApplicationMapper extends BaseMapperPlus<SysApplication, SysApplicationVo> {

}
