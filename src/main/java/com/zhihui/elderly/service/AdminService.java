package com.zhihui.elderly.service;

import com.zhihui.elderly.dto.LoginRequest;
import com.zhihui.elderly.dto.LoginResponse;
import com.zhihui.elderly.entity.Admin;

public interface AdminService {

    /**
     * 管理员登录
     */
    LoginResponse login(LoginRequest loginRequest);

    /**
     * 获取管理员信息
     */
    Admin getAdminInfo(String token);

    /**
     * 退出登录
     */
    void logout(String token);
}