package com.zhihui.elderly.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class HealthMonitorStatsDto {
    private BigDecimal avgBloodPressureHigh;
    private BigDecimal avgBloodPressureLow;
    private BigDecimal avgHeartRate;
    private BigDecimal avgBloodSugar;
    private BigDecimal avgTemperature;
    private BigDecimal avgOxygen;
    private Integer totalRecords;
    private Integer abnormalCount;
    private List<Map<String, Object>> trendData;
    private List<Map<String, Object>> recentRecords;
}