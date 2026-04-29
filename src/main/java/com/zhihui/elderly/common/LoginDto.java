package com.zhihui.elderly.common;

import lombok.Data;

/**
 * 登录请求参数
 */
@Data
public class LoginDto {
    /**
     * 手机号
     */
    private String phone;

    /**
     * 密码
     */
    private String password;

    /**
     * 登录类型：1家属 2管理员（预留）
     */
    private Integer type;
}