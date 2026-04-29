package com.zhihui.elderly.service;

import com.zhihui.elderly.dto.HealthMonitorStatsDto;
import com.zhihui.elderly.entity.HealthMonitor;
import java.util.Date;
import java.util.List;

/**
 * 健康监测记录Service接口
 */
public interface HealthMonitorService {

    /**
     * 记录健康监测数据
     */
    HealthMonitor record(HealthMonitor monitor);

    /**
     * 根据ID查询
     */
    HealthMonitor getById(Integer id);

    /**
     * 根据老人ID查询所有记录
     */
    List<HealthMonitor> getByElderId(Integer elderId);

    /**
     * 根据老人ID和监测类型查询
     */
    List<HealthMonitor> getByElderIdAndType(Integer elderId, String monitorType);

    /**
     * 根据日期范围查询
     */
    List<HealthMonitor> getByDateRange(Integer elderId, Date startDate, Date endDate);

    /**
     * 查询最新N条记录
     */
    List<HealthMonitor> getLatest(Integer elderId, Integer limit);

    /**
     * 查询异常记录
     */
    List<HealthMonitor> getAbnormal(Integer elderId);

    /**
     * 获取统计数据
     * @param elderId 老人ID
     * @param days 统计天数
     */
    HealthMonitorStatsDto getStatistics(Integer elderId, Integer days);

    /**
     * 删除记录
     */
    boolean deleteRecord(Integer id);
}