package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 家属实体类
 */
@Data
public class Family {
    /**
     * 家属ID
     */
    private Integer id;

    /**
     * 关联老人ID
     */
    private Integer elderId;

    /**
     * 家属姓名
     */
    private String name;

    /**
     * 与老人关系：儿子/女儿/配偶等
     */
    private String relation;

    /**
     * 联系电话（登录账号）
     */
    private String phone;

    /**
     * 登录密码（加密存储）
     */
    private String password;

    /**
     * 是否主联系人：1是 0否
     */
    private Integer isPrimary;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 状态：1正常 0禁用
     */
    private Integer status;

    /**
     * 最后登录时间
     */
    private Date lastLoginTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    // ===== 扩展字段（不存数据库）=====

    /**
     * 老人姓名
     */
    private String elderName;

    /**
     * 老人编号
     */
    private String elderCode;
}