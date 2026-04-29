
package com.zhihui.elderly.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AdmissionContract {
    private Integer id;
    private String contractNo;
    private Integer elderId;
    private Integer bedId;
    private Integer contractType;  // 1入住协议 2试住协议 3续约协议
    private Integer careLevel;
    private BigDecimal monthlyFee;
    private BigDecimal deposit;
    private Date startDate;
    private Date endDate;
    private Date trialEndDate;
    private Date signDate;
    private String signerName;
    private String signerRelation;
    private String contractFileUrl;
    private Integer status;  // 1生效中 2已到期 3已终止 4试住中
    private String terminationReason;
    private Date terminationDate;
    private Date createTime;
    private Date updateTime;

    // 扩展字段
    private String elderName;
    private String elderCode;
    private String bedNo;
    private String roomNo;
    private String building;
}