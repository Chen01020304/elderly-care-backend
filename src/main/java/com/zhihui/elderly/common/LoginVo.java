package com.zhihui.elderly.common;

import lombok.Data;

/**
 * 登录响应结果
 */
@Data
public class LoginVo {
    /**
     * 用户ID
     */
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 关联老人ID
     */
    private Integer elderId;

    /**
     * 老人姓名
     */
    private String elderName;

    /**
     * 关系
     */
    private String relation;

    /**
     * 是否主联系人
     */
    private Integer isPrimary;

    /**
     * 头像
     */
    private String avatar;

    /**
     * token（预留JWT）
     */
    private String token;
}