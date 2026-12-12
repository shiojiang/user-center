package com.shio.usercenter.constant;

/**
 * 用户常量
 *
 * @author shio
 */
public final class UserConstant {

    private UserConstant() {
    }

    /**
     * 用户登录态键
     */
    public static final String USER_LOGIN_STATE = "userLoginState";

    /**
     * 用户权限 0 - 普通 1 - 管理员
     */
    public static final int DEFAULT_ROLE = 0;
    public static final int ADMIN_ROLE = 1;
}
