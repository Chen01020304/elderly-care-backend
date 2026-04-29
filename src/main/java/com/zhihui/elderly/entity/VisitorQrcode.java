package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

@Data
public class VisitorQrcode {
    private Integer id;
    private String qrcodeNo;        // 二维码编号
    private Integer elderId;        // 老人ID
    private String elderName;       // 老人姓名
    private String elderCode;       // 老人编号
    private String visitorName;     // 访客姓名
    private String visitorPhone;    // 访客电话
    private Date visitDate;         // 探访日期
    private String timeSlot;        // 时间段
    private Date expireTime;        // 过期时间
    private Date useTime;           // 使用时间（核销时间）
    private Integer status;         // 状态:1有效 2已使用 3已过期 4已取消
    private String qrcodeUrl;       // 二维码图片URL
    private Date createTime;        // 创建时间

    // 状态文字
    public String getStatusText() {
        switch (status) {
            case 1: return "有效";
            case 2: return "已使用";
            case 3: return "已过期";
            case 4: return "已取消";
            default: return "未知";
        }
    }
}