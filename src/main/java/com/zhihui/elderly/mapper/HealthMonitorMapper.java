package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.HealthMonitor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface HealthMonitorMapper {

    // ========== 原有的 select 方法 ==========
    HealthMonitor selectById(@Param("id") Integer id);
    List<HealthMonitor> selectByElderId(@Param("elderId") Integer elderId);
    List<HealthMonitor> selectByElderIdAndType(@Param("elderId") Integer elderId, @Param("monitorType") String monitorType);
    List<HealthMonitor> selectByDateRange(@Param("elderId") Integer elderId, @Param("startDate") Date startDate, @Param("endDate") Date endDate);
    List<HealthMonitor> selectLatest(@Param("elderId") Integer elderId, @Param("limit") Integer limit);
    List<HealthMonitor> selectAbnormal(@Param("elderId") Integer elderId);
    int insert(HealthMonitor monitor);
    int batchInsert(@Param("list") List<HealthMonitor> list);
    int update(HealthMonitor monitor);
    int deleteById(@Param("id") Integer id);
    int deleteByElderId(@Param("elderId") Integer elderId);
    int countAbnormal(@Param("elderId") Integer elderId);
    List<Map<String, Object>> countByType(@Param("elderId") Integer elderId);

    // ========== 新增 find 方法别名（调用原有 select 方法）==========
    // 这些方法是为了兼容 Service 层调用，内部实际调用 select 方法

    default HealthMonitor findById(Integer id) {
        return selectById(id);
    }

    default List<HealthMonitor> findByElderId(Integer elderId) {
        return selectByElderId(elderId);
    }

    default List<HealthMonitor> findByElderIdAndType(Integer elderId, String monitorType) {
        return selectByElderIdAndType(elderId, monitorType);
    }

    default List<HealthMonitor> findByDateRange(Integer elderId, Date startDate, Date endDate) {
        return selectByDateRange(elderId, startDate, endDate);
    }

    default List<HealthMonitor> findLatest(Integer elderId, Integer limit) {
        return selectLatest(elderId, limit);
    }

    default List<HealthMonitor> findAbnormal(Integer elderId) {
        return selectAbnormal(elderId);
    }
}