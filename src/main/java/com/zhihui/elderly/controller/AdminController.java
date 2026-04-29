package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.dto.LoginRequest;
import com.zhihui.elderly.dto.LoginResponse;
import com.zhihui.elderly.dto.RegisterRequest;
import com.zhihui.elderly.entity.Admin;
import com.zhihui.elderly.mapper.AdminMapper;
import com.zhihui.elderly.service.AdminService;
import com.zhihui.elderly.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Resource
    private AdminMapper adminMapper;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            LoginResponse response = adminService.login(loginRequest);
            return Result.success(response);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 注册接口
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterRequest registerRequest) {
        try {
            // 1. 验证用户名是否为空
            if (registerRequest.getUsername() == null || registerRequest.getUsername().trim().isEmpty()) {
                return Result.error("用户名不能为空");
            }

            // 2. 验证密码是否为空
            if (registerRequest.getPassword() == null || registerRequest.getPassword().trim().isEmpty()) {
                return Result.error("密码不能为空");
            }

            // 3. 验证密码长度
            if (registerRequest.getPassword().length() < 6) {
                return Result.error("密码长度不能小于6位");
            }

            // 4. 验证姓名是否为空
            if (registerRequest.getName() == null || registerRequest.getName().trim().isEmpty()) {
                return Result.error("姓名不能为空");
            }

            // 5. 检查用户名是否已存在
            Admin existingAdmin = adminMapper.selectByUsername(registerRequest.getUsername());
            if (existingAdmin != null) {
                return Result.error("用户名已存在，请使用其他用户名");
            }

            // 6. 创建新的管理员对象
            Admin admin = new Admin();
            admin.setUsername(registerRequest.getUsername());

            // 7. 密码MD5加密
            String encryptedPassword = DigestUtils.md5DigestAsHex(registerRequest.getPassword().getBytes());
            admin.setPassword(encryptedPassword);

            admin.setName(registerRequest.getName());
            admin.setPhone(registerRequest.getPhone());

            // 8. 设置默认值
            admin.setRole(2);  // 默认普通管理员（1超级管理员 2普通管理员）
            admin.setStatus(1); // 默认启用

            // 9. 保存到数据库
            int result = adminMapper.insert(admin);

            if (result > 0) {
                return Result.success("注册成功，请登录");
            } else {
                return Result.error("注册失败，请稍后重试");
            }

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("注册失败：" + e.getMessage());
        }
    }

    /**
     * 获取当前管理员信息
     */
    @GetMapping("/info")
    public Result<Admin> getInfo(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            Admin admin = adminService.getAdminInfo(token);
            if (admin != null) {
                return Result.success(admin);
            }
            return Result.error("获取用户信息失败");
        } catch (Exception e) {
            return Result.error("获取用户信息失败：" + e.getMessage());
        }
    }

    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public Result<String> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        adminService.logout(token);
        return Result.success("退出成功");
    }
}