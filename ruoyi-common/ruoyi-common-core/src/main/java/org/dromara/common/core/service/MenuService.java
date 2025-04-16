package org.dromara.common.core.service;

/**
 * 通用菜单接口
 */
public interface MenuService {
    /**
     * 根据菜单ID查询菜单名称
     *
     * @param menuId 用户ID
     * @return 菜单名称
     */
    String selectMenuByPerms(String perms);
}

