package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.entity.*;
import com.zhihui.elderly.mapper.*;
import com.zhihui.elderly.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired private ElderMapper elderMapper;
    @Autowired private BedMapper bedMapper;
    @Autowired private AppointmentMapper appointmentMapper;
    @Autowired private EvaluationMapper evaluationMapper;
    @Autowired private HealthMonitorMapper healthMonitorMapper;
    @Autowired private AdmissionContractMapper contractMapper;

    @Override
    public Map<String, Object> getDashboardData() {
        Map<String, Object> dashboard = new LinkedHashMap<>();

        // 老人统计
        List<Elder> elders = elderMapper.findAll();
        long totalElders = elders.stream().filter(e -> e.getDeleted() == 0).count();
        long livingElders = elders.stream().filter(e -> e.getStatus() == 1 && e.getDeleted() == 0).count();

        // 床位统计
        List<Bed> beds = bedMapper.findAll();
        long totalBeds = beds.size();
        long occupiedBeds = beds.stream().filter(b -> b.getStatus() == 2).count();
        long availableBeds = beds.stream().filter(b -> b.getStatus() == 1).count();

        // 今日预约
        Date today = new Date();
        List<Appointment> todayAppointments = appointmentMapper.findByDate(today);
        long pendingCount = todayAppointments.stream().filter(a -> a.getStatus() == 0).count();

        // 评价统计
        List<Evaluation> evaluations = evaluationMapper.findAll();
        double avgScore = evaluations.stream()
                .filter(e -> e.getAvgScore() != null)
                .mapToDouble(e -> e.getAvgScore().doubleValue())
                .average()
                .orElse(0);

        dashboard.put("totalElders", totalElders);
        dashboard.put("livingElders", livingElders);
        dashboard.put("totalBeds", totalBeds);
        dashboard.put("occupiedBeds", occupiedBeds);
        dashboard.put("availableBeds", availableBeds);
        dashboard.put("occupancyRate", totalBeds > 0 ?
                BigDecimal.valueOf((double) occupiedBeds / totalBeds * 100).setScale(1, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
        dashboard.put("todayAppointments", todayAppointments.size());
        dashboard.put("pendingAppointments", pendingCount);
        dashboard.put("avgScore", BigDecimal.valueOf(avgScore).setScale(1, BigDecimal.ROUND_HALF_UP));

        return dashboard;
    }

    @Override
    public Map<String, Object> getElderDashboard(Integer elderId) {
        Map<String, Object> dashboard = new LinkedHashMap<>();

        // 预约统计
        List<Appointment> appointments = appointmentMapper.findByElderId(elderId);
        dashboard.put("totalAppointments", appointments.size());
        dashboard.put("approvedAppointments", appointments.stream().filter(a -> a.getStatus() == 1).count());

        // 评价统计
        List<Evaluation> evaluations = evaluationMapper.findByElderId(elderId);
        double avgScore = evaluations.stream()
                .mapToDouble(e -> e.getAvgScore() != null ? e.getAvgScore().doubleValue() : 0)
                .average().orElse(0);
        dashboard.put("totalEvaluations", evaluations.size());
        dashboard.put("avgScore", BigDecimal.valueOf(avgScore).setScale(1, BigDecimal.ROUND_HALF_UP));

        // 健康记录统计
        List<HealthMonitor> healthRecords = healthMonitorMapper.findByElderId(elderId);
        dashboard.put("totalHealthRecords", healthRecords.size());
        dashboard.put("abnormalCount", healthRecords.stream().filter(h -> h.getIsAbnormal() == 1).count());

        // 合同状态
        List<AdmissionContract> contracts = contractMapper.findByElderId(elderId);
        Optional<AdmissionContract> activeContract = contracts.stream()
                .filter(c -> c.getStatus() == 1).findFirst();
        dashboard.put("hasActiveContract", activeContract.isPresent());
        activeContract.ifPresent(c -> {
            dashboard.put("contractEndDate", c.getEndDate());
            dashboard.put("contractNo", c.getContractNo());
        });

        return dashboard;
    }

    @Override
    public Map<String, Object> getTodayStats() {
        Map<String, Object> stats = new LinkedHashMap<>();
        Date today = new Date();

        // 今日预约
        List<Appointment> todayAppointments = appointmentMapper.findByDate(today);
        stats.put("appointments", todayAppointments.size());
        stats.put("pendingAppointments", todayAppointments.stream().filter(a -> a.getStatus() == 0).count());

        // 今日健康记录
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        Date startOfDay = cal.getTime();
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        Date endOfDay = cal.getTime();

        // 需要根据实际Mapper方法调整
        stats.put("todayHealthRecords", 0);

        return stats;
    }

    @Override
    public Map<String, Object> getWeekTrend() {
        Map<String, Object> trend = new LinkedHashMap<>();
        List<Map<String, Object>> dailyData = new ArrayList<>();

        Calendar cal = Calendar.getInstance();
        for (int i = 6; i >= 0; i--) {
            cal.setTime(new Date());
            cal.add(Calendar.DAY_OF_MONTH, -i);
            Date date = cal.getTime();

            Map<String, Object> dayData = new LinkedHashMap<>();
            dayData.put("date", new java.text.SimpleDateFormat("MM/dd").format(date));
            dayData.put("appointments", appointmentMapper.findByDate(date).size());
            dayData.put("evaluations", evaluationMapper.findList(new com.zhihui.elderly.entity.Evaluation()).size());
            dailyData.add(dayData);
        }

        trend.put("dailyData", dailyData);
        return trend;
    }
}