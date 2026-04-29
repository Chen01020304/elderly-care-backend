package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.dto.HealthMonitorRequest;
import com.zhihui.elderly.dto.HealthMonitorStatsDto;
import com.zhihui.elderly.entity.HealthMonitor;
import com.zhihui.elderly.service.HealthMonitorService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

@RestController
@RequestMapping("/api/health-monitor")
@CrossOrigin
@Api(tags = "健康监测管理")
public class HealthMonitorController {

    @Autowired
    private HealthMonitorService healthMonitorService;

    @PostMapping("/record")
    @ApiOperation("记录健康监测数据")
    public Result<HealthMonitor> record(@RequestBody HealthMonitorRequest request) {
        try {
            System.out.println("接收到的数据: " + request);

            // 参数校验
            if (request.getElderId() == null) {
                return Result.error("老人ID不能为空");
            }
            if (request.getMonitorType() == null || request.getMonitorType().isEmpty()) {
                return Result.error("监测类型不能为空");
            }
            if (request.getMonitorValue() == null || request.getMonitorValue().isEmpty()) {
                return Result.error("监测值不能为空");
            }

            // 创建实体对象
            HealthMonitor monitor = new HealthMonitor();
            monitor.setElderId(request.getElderId());
            monitor.setMonitorType(request.getMonitorType());
            monitor.setMonitorValue(request.getMonitorValue());
            monitor.setNotes(request.getNotes());
            monitor.setRecorderId(request.getRecorderId());
            monitor.setRecorderName(request.getRecorderName());

            // 解析日期 - 支持多种格式
            if (request.getMonitorTime() != null && !request.getMonitorTime().isEmpty()) {
                Date monitorTime = parseDate(request.getMonitorTime());
                monitor.setMonitorTime(monitorTime);
            } else {
                monitor.setMonitorTime(new Date());
            }

            HealthMonitor result = healthMonitorService.record(monitor);
            return Result.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("记录失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @ApiOperation("根据ID查询健康记录")
    public Result<HealthMonitor> getById(@PathVariable Integer id) {
        HealthMonitor monitor = healthMonitorService.getById(id);
        return monitor != null ? Result.success(monitor) : Result.error("记录不存在");
    }

    @GetMapping("/elder/{elderId}")
    @ApiOperation("根据老人ID查询所有健康记录")
    public Result<List<HealthMonitor>> getByElderId(@PathVariable Integer elderId) {
        List<HealthMonitor> list = healthMonitorService.getByElderId(elderId);
        return Result.success(list);
    }

    @GetMapping("/statistics/{elderId}")
    @ApiOperation("获取统计数据")
    public Result<HealthMonitorStatsDto> getStatistics(
            @PathVariable Integer elderId,
            @RequestParam(defaultValue = "30") Integer days) {
        HealthMonitorStatsDto stats = healthMonitorService.getStatistics(elderId, days);
        return Result.success(stats);
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除健康记录")
    public Result<String> delete(@PathVariable Integer id) {
        boolean success = healthMonitorService.deleteRecord(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

    /**
     * 解析多种日期格式
     */
    private Date parseDate(String dateStr) {
        try {
            // 尝试解析 ISO 格式: 2026-04-23T16:00:00.000Z
            SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            isoFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return isoFormat.parse(dateStr);
        } catch (Exception e1) {
            try {
                // 尝试解析 yyyy-MM-dd HH:mm:ss 格式
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                return sdf.parse(dateStr);
            } catch (Exception e2) {
                try {
                    // 尝试解析时间戳（毫秒）
                    long timestamp = Long.parseLong(dateStr);
                    return new Date(timestamp);
                } catch (Exception e3) {
                    // 都失败，返回当前时间
                    return new Date();
                }
            }
        }
    }
}