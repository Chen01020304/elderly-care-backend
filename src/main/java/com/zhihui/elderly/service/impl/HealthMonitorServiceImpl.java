package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.dto.HealthMonitorStatsDto;
import com.zhihui.elderly.entity.HealthMonitor;
import com.zhihui.elderly.mapper.HealthMonitorMapper;
import com.zhihui.elderly.service.HealthMonitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HealthMonitorServiceImpl implements HealthMonitorService {

    @Autowired
    private HealthMonitorMapper healthMonitorMapper;

    private static final Map<String, String> MONITOR_TYPE_NAMES = new HashMap<>();
    private static final Map<String, String> MONITOR_TYPE_UNITS = new HashMap<>();

    static {
        MONITOR_TYPE_NAMES.put("blood_pressure", "血压");
        MONITOR_TYPE_NAMES.put("heart_rate", "心率");
        MONITOR_TYPE_NAMES.put("blood_sugar", "血糖");
        MONITOR_TYPE_NAMES.put("temperature", "体温");
        MONITOR_TYPE_NAMES.put("oxygen", "血氧");
        MONITOR_TYPE_NAMES.put("weight", "体重");

        MONITOR_TYPE_UNITS.put("blood_pressure", "mmHg");
        MONITOR_TYPE_UNITS.put("heart_rate", "次/分");
        MONITOR_TYPE_UNITS.put("blood_sugar", "mmol/L");
        MONITOR_TYPE_UNITS.put("temperature", "℃");
        MONITOR_TYPE_UNITS.put("oxygen", "%");
        MONITOR_TYPE_UNITS.put("weight", "kg");
    }

    @Override
    public HealthMonitor record(HealthMonitor monitor) {
        // 设置单位
        Map<String, String> units = new HashMap<>();
        units.put("heart_rate", "次/分");
        units.put("blood_pressure", "mmHg");
        units.put("blood_sugar", "mmol/L");
        units.put("temperature", "℃");
        units.put("oxygen", "%");
        units.put("weight", "kg");
        monitor.setUnit(units.get(monitor.getMonitorType()));

        // 自动判断是否异常
        monitor.setIsAbnormal(checkAbnormal(monitor.getMonitorType(), monitor.getMonitorValue()) ? 1 : 0);
        monitor.setRecordTime(new Date());

        healthMonitorMapper.insert(monitor);
        return monitor;
    }

    @Override
    public HealthMonitor getById(Integer id) {
        return healthMonitorMapper.selectById(id);
    }

    @Override
    public List<HealthMonitor> getByElderId(Integer elderId) {
        return healthMonitorMapper.selectByElderId(elderId);
    }

    @Override
    public List<HealthMonitor> getByElderIdAndType(Integer elderId, String monitorType) {
        return healthMonitorMapper.selectByElderIdAndType(elderId, monitorType);
    }

    @Override
    public List<HealthMonitor> getByDateRange(Integer elderId, Date startDate, Date endDate) {
        return healthMonitorMapper.selectByDateRange(elderId, startDate, endDate);
    }

    @Override
    public List<HealthMonitor> getLatest(Integer elderId, Integer limit) {
        return healthMonitorMapper.selectLatest(elderId, limit);
    }

    @Override
    public List<HealthMonitor> getAbnormal(Integer elderId) {
        return healthMonitorMapper.selectAbnormal(elderId);
    }

    @Override
    public HealthMonitorStatsDto getStatistics(Integer elderId, Integer days) {
        HealthMonitorStatsDto stats = new HealthMonitorStatsDto();

        Calendar cal = Calendar.getInstance();
        Date endDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, -days);
        Date startDate = cal.getTime();

        List<HealthMonitor> records = healthMonitorMapper.selectByDateRange(elderId, startDate, endDate);

        if (records.isEmpty()) {
            stats.setTotalRecords(0);
            stats.setAbnormalCount(0);
            stats.setAvgHeartRate(BigDecimal.ZERO);
            stats.setAvgBloodPressureHigh(BigDecimal.ZERO);
            stats.setAvgBloodPressureLow(BigDecimal.ZERO);
            stats.setAvgBloodSugar(BigDecimal.ZERO);
            stats.setAvgTemperature(BigDecimal.ZERO);
            stats.setAvgOxygen(BigDecimal.ZERO);
            stats.setTrendData(new ArrayList<>());
            stats.setRecentRecords(new ArrayList<>());
            return stats;
        }

        stats.setTotalRecords(records.size());
        stats.setAbnormalCount((int) records.stream().filter(r -> r.getIsAbnormal() == 1).count());

        // 计算心率平均值
        List<HealthMonitor> hrRecords = records.stream()
                .filter(r -> "heart_rate".equals(r.getMonitorType()))
                .collect(Collectors.toList());
        if (!hrRecords.isEmpty()) {
            double avg = hrRecords.stream()
                    .mapToDouble(r -> Double.parseDouble(r.getMonitorValue()))
                    .average()
                    .orElse(0);
            stats.setAvgHeartRate(BigDecimal.valueOf(avg).setScale(1, RoundingMode.HALF_UP));
        } else {
            stats.setAvgHeartRate(BigDecimal.ZERO);
        }

        // 计算血糖平均值
        List<HealthMonitor> bsRecords = records.stream()
                .filter(r -> "blood_sugar".equals(r.getMonitorType()))
                .collect(Collectors.toList());
        if (!bsRecords.isEmpty()) {
            double avg = bsRecords.stream()
                    .mapToDouble(r -> Double.parseDouble(r.getMonitorValue()))
                    .average()
                    .orElse(0);
            stats.setAvgBloodSugar(BigDecimal.valueOf(avg).setScale(1, RoundingMode.HALF_UP));
        } else {
            stats.setAvgBloodSugar(BigDecimal.ZERO);
        }

        // 计算体温平均值
        List<HealthMonitor> tempRecords = records.stream()
                .filter(r -> "temperature".equals(r.getMonitorType()))
                .collect(Collectors.toList());
        if (!tempRecords.isEmpty()) {
            double avg = tempRecords.stream()
                    .mapToDouble(r -> Double.parseDouble(r.getMonitorValue()))
                    .average()
                    .orElse(0);
            stats.setAvgTemperature(BigDecimal.valueOf(avg).setScale(1, RoundingMode.HALF_UP));
        } else {
            stats.setAvgTemperature(BigDecimal.ZERO);
        }

        // 趋势数据
        Map<String, List<HealthMonitor>> groupedByDate = records.stream()
                .collect(Collectors.groupingBy(r -> {
                    Calendar c = Calendar.getInstance();
                    c.setTime(r.getMonitorTime());
                    return c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH);
                }));

        List<Map<String, Object>> trendData = new ArrayList<>();
        for (Map.Entry<String, List<HealthMonitor>> entry : groupedByDate.entrySet()) {
            Map<String, Object> dayData = new HashMap<>();
            dayData.put("date", entry.getKey());
            dayData.put("count", entry.getValue().size());
            trendData.add(dayData);
        }
        trendData.sort((a, b) -> a.get("date").toString().compareTo(b.get("date").toString()));
        stats.setTrendData(trendData);

        // 最近记录
        List<Map<String, Object>> recentRecords = records.stream()
                .sorted((a, b) -> b.getMonitorTime().compareTo(a.getMonitorTime()))
                .limit(20)
                .map(r -> {
                    Map<String, Object> m = new HashMap<>();
                    m.put("id", r.getId());
                    m.put("monitorType", MONITOR_TYPE_NAMES.getOrDefault(r.getMonitorType(), r.getMonitorType()));
                    m.put("monitorValue", r.getMonitorValue() + MONITOR_TYPE_UNITS.getOrDefault(r.getMonitorType(), ""));
                    m.put("monitorTime", r.getMonitorTime());
                    m.put("isAbnormal", r.getIsAbnormal());
                    m.put("notes", r.getNotes());
                    return m;
                })
                .collect(Collectors.toList());
        stats.setRecentRecords(recentRecords);

        return stats;
    }

    @Override
    public boolean deleteRecord(Integer id) {
        return healthMonitorMapper.deleteById(id) > 0;
    }

    private boolean checkAbnormal(String monitorType, String value) {
        try {
            double v = Double.parseDouble(value);
            switch (monitorType) {
                case "heart_rate":
                    return v < 60 || v > 100;
                case "temperature":
                    return v < 36.0 || v > 37.2;
                case "oxygen":
                    return v < 95;
                case "blood_sugar":
                    return v < 3.9 || v > 6.1;
                default:
                    return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }
}