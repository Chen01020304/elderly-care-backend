package com.zhihui.elderly.common;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

/**
 * 评价统计VO
 */
@Data
public class EvaluationStats {
    /**
     * 总评价数
     */
    private Integer total;

    /**
     * 平均分
     */
    private BigDecimal avgScore;

    /**
     * 护理平均分
     */
    private BigDecimal avgNursingScore;

    /**
     * 餐饮平均分
     */
    private BigDecimal avgMealScore;

    /**
     * 环境平均分
     */
    private BigDecimal avgEnvironmentScore;

    /**
     * 活动平均分
     */
    private BigDecimal avgActivityScore;

    /**
     * 评分分布（1-5星各有多少条）
     */
    private Map<Integer, Integer> scoreDistribution;

    /**
     * 本月评价数
     */
    private Integer thisMonth;

    /**
     * 待回复数
     */
    private Integer pendingReply;

    /**
     * 好评率（4星及以上）
     */
    private String positiveRate;
}