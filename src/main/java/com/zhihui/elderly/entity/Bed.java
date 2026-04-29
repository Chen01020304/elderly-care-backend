package com.zhihui.elderly.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 床位实体类
 */
@Data
public class Bed {
    /**
     * 床位ID
     */
    private Integer id;

    /**
     * 床位编号（如A101-1）
     */
    private String bedNo;

    /**
     * 房间号
     */
    private String roomNo;

    /**
     * 所在楼层
     */
    private Integer floor;

    /**
     * 楼栋
     */
    private String building;

    /**
     * 床位类型：1单人间 2双人间 3多人间
     */
    private Integer bedType;

    /**
     * 状态：1空闲 2已入住 3维修 4清洁
     */
    private Integer status;

    /**
     * 当前入住老人ID
     */
    private Integer currentElderId;

    /**
     * 本次入住时间
     */
    private Date checkInDate;

    /**
     * 预计离院时间
     */
    private Date expectedCheckOut;

    /**
     * 是否有窗：1是 0否
     */
    private Integer hasWindows;

    /**
     * 是否独立卫生间：1是 0否
     */
    private Integer hasToilet;

    /**
     * 床位价格/月
     */
    private BigDecimal price;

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

    // ===== 扩展字段（不存数据库，用于展示）=====

    /**
     * 入住老人姓名（联表查询用）
     */
    private String elderName;

    /**
     * 入住老人编号
     */
    private String elderCode;
}