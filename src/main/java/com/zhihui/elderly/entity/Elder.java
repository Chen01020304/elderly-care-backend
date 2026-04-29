package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 老人实体类
 */
@Data
public class Elder {
    /**
     * 老人ID
     */
    private Integer id;

    /**
     * 老人编号（如E2024001）
     */
    private String code;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别：1男 2女
     */
    private Integer gender;

    /**
     * 出生日期
     */
    private Date birthday;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 本人电话
     */
    private String phone;

    /**
     * 紧急联系人
     */
    private String emergencyContact;

    /**
     * 紧急电话
     */
    private String emergencyPhone;

    /**
     * 健康状况描述
     */
    private String healthStatus;

    /**
     * 既往病史
     */
    private String medicalHistory;

    /**
     * 过敏史
     */
    private String allergyInfo;

    /**
     * 饮食禁忌
     */
    private String dietaryRestrictions;

    /**
     * 常用药品
     */
    private String medicationInfo;

    /**
     * 护理等级：1一级 2二级 3三级
     */
    private Integer careLevel;

    /**
     * 入住日期
     */
    private Date admissionDate;

    /**
     * 离院日期
     */
    private Date dischargeDate;

    /**
     * 当前床位ID
     */
    private Integer bedId;

    /**
     * 状态：1在住 2离院 3临时外出
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 逻辑删除：0正常 1删除
     */
    private Integer deleted;
}