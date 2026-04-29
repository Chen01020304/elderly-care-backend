package com.zhihui.elderly.entity;

import lombok.Data;
import java.util.Date;

/**
 * 仪表盘配置实体类
 */
@Data
public class DashboardConfig {
    /**
     * 配置ID
     */
    private Integer id;

    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 用户类型：1管理员
     */
    private Integer userType;

    /**
     * 组件类型：如 stats, chart, appointment, evaluation等
     */
    private String widgetType;

    /**
     * 组件排序
     */
    private Integer widgetOrder;

    /**
     * 是否显示：1显示 0隐藏
     */
    private Integer isVisible;

    /**
     * 组件配置（JSON格式）
     */
    private String config;

    /**
     * 创建时间
     */
    private Date createTime;
}