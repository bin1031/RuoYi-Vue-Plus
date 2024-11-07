package org.dromara.common.log.aspect;

import org.dromara.common.core.domain.model.LoginUser;

public interface CommonLogTenantIntercept {

    Object getTenantId();
    String getUsername();

    String getDeptName();
}
