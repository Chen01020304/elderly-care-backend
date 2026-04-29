package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.dto.LoginRequest;
import com.zhihui.elderly.dto.LoginResponse;
import com.zhihui.elderly.entity.Admin;
import com.zhihui.elderly.mapper.AdminMapper;
import com.zhihui.elderly.service.AdminService;
import com.zhihui.elderly.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 管理员服务实现类
 */
@Service
public class AdminServiceImpl implements AdminService {

    @Resource
    private AdminMapper adminMapper;

    @Autowired
    private JwtUtil jwtUtil;

    // token黑名单（简单实现，生产环境用Redis）
    private static final ConcurrentHashMap<String, LocalDateTime> TOKEN_BLACKLIST = new ConcurrentHashMap<>();

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new RuntimeException("用户名和密码不能为空");
        }

        // 根据用户名查询管理员
        Admin admin = adminMapper.selectByUsername(username);

        // 验证账号
        if (admin == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 验证状态
        if (admin.getStatus() != 1) {
            throw new RuntimeException("账号已被禁用");
        }

        // 验证密码（MD5加密）
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!encryptedPassword.equals(admin.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 验证角色（只允许管理员和超级管理员登录）
        if (admin.getRole() == null || (admin.getRole() != 1 && admin.getRole() != 2)) {
            throw new RuntimeException("您没有权限登录本系统");
        }

        // 生成token
        String token = jwtUtil.generateToken(admin.getId(), admin.getUsername());

        // 更新最后登录时间（如果需要记录IP，可以从request获取）
        adminMapper.updateLoginInfo(admin.getId(), null);

        // 清理敏感信息
        admin.cleanSensitiveInfo();

        return new LoginResponse(token, admin);
    }

    @Override
    public Admin getAdminInfo(String token) {
        if (!StringUtils.hasText(token)) {
            return null;
        }

        // 检查token是否在黑名单
        if (TOKEN_BLACKLIST.containsKey(token)) {
            return null;
        }

        // 验证token
        if (!jwtUtil.validateToken(token)) {
            return null;
        }

        // 获取用户名
        String username = jwtUtil.getUsernameFromToken(token);
        if (!StringUtils.hasText(username)) {
            return null;
        }

        // 查询管理员
        Admin admin = adminMapper.selectByUsername(username);

        if (admin != null) {
            admin.cleanSensitiveInfo();
        }

        return admin;
    }

    @Override
    public void logout(String token) {
        if (StringUtils.hasText(token)) {
            TOKEN_BLACKLIST.put(token, LocalDateTime.now());
        }
    }
}