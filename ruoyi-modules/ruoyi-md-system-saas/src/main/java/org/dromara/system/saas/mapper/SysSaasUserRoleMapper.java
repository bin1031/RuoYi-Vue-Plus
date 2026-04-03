package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasUserRole;

import java.util.List;

/**
 * 用户与角色关联表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasUserRoleMapper extends BaseMapperPlus<SysSaasUserRole, SysSaasUserRole> {

    List<Long> selectUserIdsByRoleId(Long roleId);

}
