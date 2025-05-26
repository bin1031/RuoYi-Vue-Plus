package org.dromara.common.core.service;

import java.util.Map;

/**
 * 通用 角色服务
 *
 * @author AprilWind
 */
public interface RoleService {
    /**
     * 根据用户ID查询角色权限
     *
     * @param userId 用户ID
     * @return 角色权限 roleKey:roleName
     */
    Map<String, String> selectRoleKeysByUserId(Long userId);
}
