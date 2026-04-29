package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.LifeRecord;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 生活记录Service接口
 */
public interface LifeRecordService {

    /**
     * 查询所有记录
     */
    List<LifeRecord> findAll();

    /**
     * 根据ID查询
     */
    LifeRecord findById(Integer id);

    /**
     * 根据老人ID查询
     */
    List<LifeRecord> findByElderId(Integer elderId);

    /**
     * 根据老人ID和时间范围查询
     */
    List<LifeRecord> findByElderIdAndDateRange(Integer elderId, Date startDate, Date endDate);

    /**
     * 条件查询
     */
    List<LifeRecord> findList(LifeRecord record);

    /**
     * 查询最新记录
     */
    List<LifeRecord> findLatest(Integer limit);

    /**
     * 查询老人最新记录
     */
    List<LifeRecord> findLatestByElderId(Integer elderId, Integer limit);

    /**
     * 按时间轴查询（年月）
     */
    List<LifeRecord> findByYearMonth(Integer elderId, Integer year, Integer month);

    /**
     * 新增记录
     */
    int insert(LifeRecord record);

    /**
     * 修改记录
     */
    int update(LifeRecord record);

    /**
     * 删除记录
     */
    int deleteById(Integer id);

    /**
     * 根据老人ID删除
     */
    int deleteByElderId(Integer elderId);

    /**
     * 点赞
     */
    boolean like(Integer id);

    /**
     * 获取时间轴（按年月分组）
     */
    List<Map<String, Object>> getTimeline(Integer elderId);

    /**
     * 获取统计数据
     */
    Map<String, Object> getStatistics(Integer elderId);
}