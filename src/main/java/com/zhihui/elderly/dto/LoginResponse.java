package com.zhihui.elderly.dto;

import com.zhihui.elderly.entity.Admin;

/**
 * 登录响应DTO
 */
public class LoginResponse {

    /**
     * JWT令牌
     */
    private String token;

    /**
     * 管理员信息
     */
    private Admin adminInfo;

    // 无参构造
    public LoginResponse() {
    }

    // 有参构造
    public LoginResponse(String token, Admin adminInfo) {
        this.token = token;
        this.adminInfo = adminInfo;
    }

    // getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Admin getAdminInfo() {
        return adminInfo;
    }

    public void setAdminInfo(Admin adminInfo) {
        this.adminInfo = adminInfo;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "token='" + token + '\'' +
                ", adminInfo=" + adminInfo +
                '}';
    }
}