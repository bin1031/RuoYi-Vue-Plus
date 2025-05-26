package org.dromara.common.satoken.core.service;

import cn.dev33.satoken.stp.StpInterface;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.enums.UserType;
import org.dromara.common.core.service.RoleService;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.satoken.utils.LoginHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * sa-token 权限管理实现类
 *
 * @author Lion Li
 */
public class SaPermissionImpl implements StpInterface {

    /**
     * 获取菜单权限列表
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        UserType userType = UserType.getUserType(loginUser.getUserType());
        if (userType == UserType.SYS_USER) {
            return new ArrayList<>(loginUser.getMenuPermission());
        } else if (userType == UserType.APP_USER) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }

    /**
     * 获取角色权限列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        if (loginId != null) {
            //  查询指定用户权限
            if (loginId instanceof Long) {
                Long selectUserId = (Long) loginId;
                Long userId = null;
                if (loginUser != null) {
                    userId = loginUser.getUserId();
                }
                if (!selectUserId.equals(userId)) {
                    // 查询的不是当前登录用户 那么查询数据库指定用户的权限
                    RoleService roleService = SpringUtils.getBean("sysRoleServiceImpl");
                    Map<String, String> roleKeysByUserId = roleService.selectRoleKeysByUserId(selectUserId);
                    Set<String> roleKeySet = roleKeysByUserId.keySet();
                    return new ArrayList<>(roleKeySet);
                } // else 查询的是当前登录用户 走原来的逻辑
            }
        }

        UserType userType = UserType.getUserType(loginUser.getUserType());
        if (userType == UserType.SYS_USER) {
            return new ArrayList<>(loginUser.getRolePermission());
        } else if (userType == UserType.APP_USER) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }
}
