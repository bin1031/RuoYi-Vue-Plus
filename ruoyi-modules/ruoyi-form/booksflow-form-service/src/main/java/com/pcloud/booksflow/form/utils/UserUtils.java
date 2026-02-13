package com.pcloud.booksflow.form.utils;

import com.pcloud.common.utils.RequestContextHolderUtil;
import com.pcloud.common.utils.SessionUtil;

public class UserUtils {
    public static Long getUserId() {
        String token = RequestContextHolderUtil.getRequest().getHeader("token");
        return (Long) SessionUtil.getVlaue(token, SessionUtil.PARTY_ID);
    }

    public static Long getTenantId() {
        String token = RequestContextHolderUtil.getRequest().getHeader("token");
        return (Long) SessionUtil.getVlaue(token, SessionUtil.TENANT_ID);
    }
}
