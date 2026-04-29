package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 生活记录实体类
 */
@Data
public class LifeRecord {
    /**
     * 记录ID
     */
    private Integer id;

    /**
     * 老人ID
     */
    private Integer elderId;

    /**
     * 类型：1饮食 2康复 3娱乐 4健康测量 5其他
     */
    private Integer recordType;

    /**
     * 标题
     */
    private String title;

    /**
     * 详细内容
     */
    private String content;

    /**
     * 图片URL，多个用逗号分隔
     */
    private String images;

    /**
     * 视频URL
     */
    private String videoUrl;

    /**
     * 发布人ID（关联管理员表）
     */
    private Integer publisherId;

    /**
     * 发布人姓名
     */
    private String publisherName;

    /**
     * 发生时间
     */
    private Date recordTime;

    /**
     * 发布时间
     */
    private Date publishTime;

    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 评论数
     */
    private Integer commentCount;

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
     * 图片列表（用于前端展示）
     */
    private String[] imageList;
}