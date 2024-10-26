package org.dromara.web.utils;

/**
 * 公共的返回码
 */
public enum ResultCode {
    /**
     * 系统错误返回码
     */
    SUCCESS(true,10000,"操作成功"),
    FAIL(false,10001,"操作失败"),
    /*****************************************************************************权限类 end********************************************************************************/
    ;

    /**
     * 操作是否成功
     */
    boolean success;

    /**
     * 操作代码
     */
    int code;

    /**
     * 提示信息
     */
    String message;

    ResultCode(boolean success, int code, String message){
        this.success = success;
        this.code = code;
        this.message = message;
    }

    public boolean success() {
        return success;
    }

    public int code() {
        return code;
    }

    public String message() {
        return message;
    }

}
