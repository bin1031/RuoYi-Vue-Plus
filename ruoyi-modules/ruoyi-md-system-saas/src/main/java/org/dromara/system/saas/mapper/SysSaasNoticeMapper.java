package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasNotice;
import org.dromara.system.saas.domain.vo.SysSaasNoticeVo;

/**
 * 通知公告表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasNoticeMapper extends BaseMapperPlus<SysSaasNotice, SysSaasNoticeVo> {

}
