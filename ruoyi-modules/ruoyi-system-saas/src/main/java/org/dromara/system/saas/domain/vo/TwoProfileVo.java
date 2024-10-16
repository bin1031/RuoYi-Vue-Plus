package org.dromara.system.saas.domain.vo;

import lombok.Data;

/**
 * 用户个人信息
 *
 * @author Michelle.Chung
 */
@Data
public class TwoProfileVo {

    /**
     * 用户信息
     */
    private SysSaasUserVo user;

    /**
     * 用户所属角色组
     */
    private String roleGroup;

    /**
     * 用户所属岗位组
     */
    private String postGroup;


}
