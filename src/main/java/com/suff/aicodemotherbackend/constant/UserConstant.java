package com.suff.aicodemotherbackend.constant;

/**
 * 用户常量
 * 存放所有和用户相关的固定值
 */
public interface UserConstant {

    /**
     * 用户登录态键（存到 Session 里的 key）
     * 作用：登录后把用户信息存在 session 里，用这个当 key
     */
    String USER_LOGIN_STATE = "user_login";

    // 权限角色
    /**
     * 普通用户
     */
    String DEFAULT_ROLE = "user";

    /**
     * 管理员
     */
    String ADMIN_ROLE = "admin";
}