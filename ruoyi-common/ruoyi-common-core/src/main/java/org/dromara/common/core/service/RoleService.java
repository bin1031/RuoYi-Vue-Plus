package org.dromara.common.core.service;

/**
 * 通用 角色服务
 *
 * @author AprilWind
 */
public interface RoleService {
    /**
     * 根据roleKey查询角色名称
     *
     * @param roleKey roleKey
     * @return 角色名称
     */
    String selectRoleByRoleKey(String roleKey);
}
