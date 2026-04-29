package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 生活记录评论实体类
 */
@Data
public class RecordComment {
    /**
     * 评论ID
     */
    private Integer id;

    /**
     * 记录ID
     */
    private Integer recordId;

    /**
     * 评论人类型：1家属 2管理员
     */
    private Integer commentatorType;

    /**
     * 评论人ID
     */
    private Integer commentatorId;

    /**
     * 评论人姓名
     */
    private String commentatorName;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 创建时间
     */
    private Date createTime;
}