
package com.zhihui.elderly.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class MoveOutApplication {
    private Integer id;
    private String applicationNo;
    private Integer elderId;
    private Integer contractId;
    private Date expectedMoveOutDate;
    private String reason;
    private String reasonType;  // 康复出院/转院/家庭原因/经济原因/其他
    private Integer status;  // 0待审核 1已通过 2已拒绝 3已取消
    private Date auditTime;
    private Integer auditorId;
    private String auditRemark;
    private Date actualMoveOutDate;
    private BigDecimal refundAmount;
    private Date createTime;
    private Date updateTime;

    // 扩展字段
    private String elderName;
    private String elderCode;
    private String auditorName;
}