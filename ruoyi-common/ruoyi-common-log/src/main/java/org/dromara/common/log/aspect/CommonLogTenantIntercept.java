package org.dromara.common.log.aspect;

public interface CommonLogTenantIntercept {

    Object getTenantId();
    String getUsername();

    String getDeptName();
}
