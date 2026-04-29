package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 探视预约实体类
 */
@Data
public class Appointment {
    /**
     * 预约ID
     */
    private Integer id;

    /**
     * 预约编号（Y+年月日+序号）
     */
    private String appointmentNo;

    /**
     * 老人ID
     */
    private Integer elderId;

    /**
     * 家属ID
     */
    private Integer familyId;

    /**
     * 家属姓名
     */
    private String familyName;

    /**
     * 家属电话
     */
    private String familyPhone;

    /**
     * 预约日期
     */
    private Date appointmentDate;

    /**
     * 时间段：09:00-11:00, 14:00-16:00, 19:00-20:00
     */
    private String timeSlot;

    /**
     * 探视人数
     */
    private Integer visitorCount;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 是否需要辅助：1是 0否
     */
    private Integer needsAssist;

    /**
     * 状态：0待审核 1已通过 2已拒绝 3已取消
     */
    private Integer status;

    /**
     * 审核备注（拒绝原因等）
     */
    private String auditRemark;

    /**
     * 审核时间
     */
    private Date auditTime;

    /**
     * 审核人ID（管理员）
     */
    private Integer auditorId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    // ===== 扩展字段 =====

    /**
     * 老人姓名
     */
    private String elderName;

    /**
     * 老人编号
     */
    private String elderCode;

    /**
     * 审核人姓名
     */
    private String auditorName;

    /**
     * 状态文字描述
     */
    public String getStatusText() {
        switch (status) {
            case 0: return "待审核";
            case 1: return "已通过";
            case 2: return "已拒绝";
            case 3: return "已取消";
            default: return "未知";
        }
    }
}