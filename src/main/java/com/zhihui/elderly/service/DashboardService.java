// DashboardService.java
package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.Appointment;

import java.util.*;

public interface DashboardService {
    Map<String, Object> getDashboardData();
    Map<String, Object> getElderDashboard(Integer elderId);
    Map<String, Object> getTodayStats();
    Map<String, Object> getWeekTrend();
}

