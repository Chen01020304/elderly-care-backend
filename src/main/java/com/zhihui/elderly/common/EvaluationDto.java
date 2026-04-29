package com.zhihui.elderly.common;

import lombok.Data;

/**
 * 评价提交DTO
 */
@Data
public class EvaluationDto {
    /**
     * 老人ID
     */
    private Integer elderId;

    /**
     * 家属ID
     */
    private Integer familyId;

    /**
     * 护理服务评分
     */
    private Integer nursingScore;

    /**
     * 餐饮质量评分
     */
    private Integer mealScore;

    /**
     * 环境卫生评分
     */
    private Integer environmentScore;

    /**
     * 文娱活动评分
     */
    private Integer activityScore;

    /**
     * 评价内容
     */
    private String content;

    /**
     * 图片列表
     */
    private String[] images;

    /**
     * 是否匿名
     */
    private Boolean isAnonymous;
}