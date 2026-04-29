package com.zhihui.elderly.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 评价反馈实体类
 */
@Data
public class Evaluation {
    /**
     * 评价ID
     */
    private Integer id;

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
     * 护理服务评分（1-5星）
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
     * 平均分
     */
    private BigDecimal avgScore;

    /**
     * 评价内容
     */
    private String content;

    /**
     * 图片，多个用逗号分隔
     */
    private String images;

    /**
     * 是否匿名：1是 0否
     */
    private Integer isAnonymous;

    /**
     * 机构回复
     */
    private String replyContent;

    /**
     * 回复时间
     */
    private Date replyTime;

    /**
     * 回复人ID（管理员）
     */
    private Integer replierId;

    /**
     * 状态：1显示 0隐藏
     */
    private Integer status;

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
     * 回复人姓名
     */
    private String replierName;

    /**
     * 图片列表（用于前端展示）
     */
    private String[] imageList;

    /**
     * 是否已回复
     */
    public boolean isReplied() {
        return replyContent != null && !replyContent.isEmpty();
    }
}