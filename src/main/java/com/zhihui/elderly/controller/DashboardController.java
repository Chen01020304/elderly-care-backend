package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.service.DashboardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
@Api(tags = "仪表盘")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/admin")
    @ApiOperation("管理员仪表盘数据")
    public Result<Map<String, Object>> getAdminDashboard() {
        return Result.success(dashboardService.getDashboardData());
    }

    @GetMapping("/elder/{elderId}")
    @ApiOperation("老人仪表盘数据")
    public Result<Map<String, Object>> getElderDashboard(@PathVariable Integer elderId) {
        return Result.success(dashboardService.getElderDashboard(elderId));
    }

    @GetMapping("/today")
    @ApiOperation("今日统计")
    public Result<Map<String, Object>> getTodayStats() {
        return Result.success(dashboardService.getTodayStats());
    }

    @GetMapping("/trend")
    @ApiOperation("近7天趋势")
    public Result<Map<String, Object>> getWeekTrend() {
        return Result.success(dashboardService.getWeekTrend());
    }
}
