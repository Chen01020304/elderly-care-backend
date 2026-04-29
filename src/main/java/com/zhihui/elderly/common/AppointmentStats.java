package com.zhihui.elderly.common;

import lombok.Data;

/**
 * 预约统计VO
 */
@Data
public class AppointmentStats {
    /**
     * 总预约数
     */
    private Integer total;

    /**
     * 待审核数
     */
    private Integer pending;

    /**
     * 已通过数
     */
    private Integer approved;

    /**
     * 已拒绝数
     */
    private Integer rejected;

    /**
     * 已取消数
     */
    private Integer cancelled;

    /**
     * 今日预约数
     */
    private Integer today;

    /**
     * 本周预约数
     */
    private Integer thisWeek;

    /**
     * 本月预约数
     */
    private Integer thisMonth;
}