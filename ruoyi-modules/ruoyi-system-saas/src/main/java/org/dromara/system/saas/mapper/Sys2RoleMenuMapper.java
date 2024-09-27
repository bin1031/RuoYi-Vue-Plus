package org.dromara.system.saas.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2RoleMenu;

/**
 * 角色与菜单关联表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2RoleMenuMapper extends BaseMapperPlus<Sys2RoleMenu, Sys2RoleMenu> {

}
