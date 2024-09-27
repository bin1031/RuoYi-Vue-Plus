package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2Notice;
import org.dromara.system.saas.domain.vo.Sys2NoticeVo;

/**
 * 通知公告表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2NoticeMapper extends BaseMapperPlus<Sys2Notice, Sys2NoticeVo> {

}
