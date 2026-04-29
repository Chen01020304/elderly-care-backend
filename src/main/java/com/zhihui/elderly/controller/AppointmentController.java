package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.AppointmentStats;
import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.Appointment;
import com.zhihui.elderly.service.AppointmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 预约控制器
 */
@RestController
@RequestMapping("/api/appointment")
@CrossOrigin
@Api(tags = "预约管理接口", description = "提供预约的增删改查、审核、统计等功能")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    /**
     * 查询所有预约
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有预约", notes = "获取系统中所有的预约记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<Appointment>> list() {
        List<Appointment> list = appointmentService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询预约", notes = "根据预约ID获取预约详情")
    @ApiImplicitParam(name = "id", value = "预约ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Appointment> getById(@PathVariable Integer id) {
        Appointment appointment = appointmentService.findById(id);
        if (appointment != null) {
            return Result.success(appointment);
        } else {
            return Result.error("预约不存在");
        }
    }

    /**
     * 根据老人ID查询
     */
    @GetMapping("/elder/{elderId}")
    @ApiOperation(value = "根据老人ID查询预约", notes = "获取指定老人的所有预约记录")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Appointment>> getByElderId(@PathVariable Integer elderId) {
        List<Appointment> list = appointmentService.findByElderId(elderId);
        return Result.success(list);
    }

    /**
     * 根据家属ID查询
     */
    @GetMapping("/family/{familyId}")
    @ApiOperation(value = "根据家属ID查询预约", notes = "获取指定家属的所有预约记录")
    @ApiImplicitParam(name = "familyId", value = "家属ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Appointment>> getByFamilyId(@PathVariable Integer familyId) {
        List<Appointment> list = appointmentService.findByFamilyId(familyId);
        return Result.success(list);
    }

    /**
     * 根据状态查询
     */
    @GetMapping("/status/{status}")
    @ApiOperation(value = "根据状态查询预约", notes = "获取指定状态的所有预约记录（0-待审核，1-已通过，2-已拒绝，3-已取消，4-已完成）")
    @ApiImplicitParam(name = "status", value = "预约状态", required = true, dataType = "int", paramType = "path",
            allowableValues = "0,1,2,3,4", example = "0")
    public Result<List<Appointment>> getByStatus(@PathVariable Integer status) {
        List<Appointment> list = appointmentService.findByStatus(status);
        return Result.success(list);
    }

    /**
     * 根据日期查询
     */
    @GetMapping("/date")
    @ApiOperation(value = "根据日期查询预约", notes = "获取指定日期的所有预约记录")
    @ApiImplicitParam(name = "date", value = "日期(yyyy-MM-dd)", required = true, dataType = "string", paramType = "query", example = "2024-01-01")
    public Result<List<Appointment>> getByDate(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        List<Appointment> list = appointmentService.findByDate(date);
        return Result.success(list);
    }

    /**
     * 根据日期范围查询
     */
    @GetMapping("/dateRange")
    @ApiOperation(value = "根据日期范围查询预约", notes = "获取指定日期范围内的所有预约记录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "startDate", value = "开始日期(yyyy-MM-dd)", required = true, dataType = "string", paramType = "query", example = "2024-01-01"),
            @ApiImplicitParam(name = "endDate", value = "结束日期(yyyy-MM-dd)", required = true, dataType = "string", paramType = "query", example = "2024-01-31")
    })
    public Result<List<Appointment>> getByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        List<Appointment> list = appointmentService.findByDateRange(startDate, endDate);
        return Result.success(list);
    }

    /**
     * 条件查询
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询预约", notes = "根据传入的预约对象条件进行查询")
    public Result<List<Appointment>> search(@RequestBody Appointment appointment) {
        List<Appointment> list = appointmentService.findList(appointment);
        return Result.success(list);
    }

    /**
     * 查询待审核列表
     */
    @GetMapping("/pending")
    @ApiOperation(value = "查询待审核预约", notes = "获取所有待审核的预约记录")
    public Result<List<Appointment>> getPendingList() {
        List<Appointment> list = appointmentService.findPendingList();
        return Result.success(list);
    }

    /**
     * 新增预约（家属端）
     */
    @PostMapping("/add")
    @ApiOperation(value = "新增预约", notes = "家属端新增预约记录")
    public Result<Appointment> add(@RequestBody Appointment appointment) {
        try {
            Appointment result = appointmentService.add(appointment);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改预约（家属端）
     */
    @PutMapping("/update")
    @ApiOperation(value = "修改预约", notes = "家属端修改预约记录")
    public Result<String> update(@RequestBody Appointment appointment) {
        try {
            int rows = appointmentService.update(appointment);
            if (rows > 0) {
                return Result.success("修改成功");
            } else {
                return Result.error("修改失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 审核预约（后台）
     */
    @PostMapping("/audit")
    @ApiOperation(value = "审核预约", notes = "后台审核预约记录（通过/拒绝）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "预约ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "status", value = "审核状态(1-通过，2-拒绝)", required = true, dataType = "int", paramType = "query", allowableValues = "1,2", example = "1"),
            @ApiImplicitParam(name = "remark", value = "审核备注", dataType = "string", paramType = "query", example = "审核通过"),
            @ApiImplicitParam(name = "auditorId", value = "审核人ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    public Result<String> audit(
            @RequestParam Integer id,
            @RequestParam Integer status,
            @RequestParam(required = false) String remark,
            @RequestParam Integer auditorId) {
        try {
            int rows = appointmentService.audit(id, status, remark, auditorId);
            if (rows > 0) {
                String statusText = status == 1 ? "通过" : "拒绝";
                return Result.success("审核" + statusText + "成功");
            } else {
                return Result.error("审核失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 家属取消预约
     */
    @PostMapping("/cancel/{id}")
    @ApiOperation(value = "家属取消预约", notes = "家属端取消待审核的预约记录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "预约ID", required = true, dataType = "int", paramType = "path", example = "1"),
            @ApiImplicitParam(name = "familyId", value = "家属ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    public Result<String> cancelByFamily(@PathVariable Integer id, @RequestParam Integer familyId) {
        int rows = appointmentService.cancelByFamily(id, familyId);
        if (rows > 0) {
            return Result.success("取消成功");
        } else {
            return Result.error("取消失败，只有待审核的预约可以取消");
        }
    }

    /**
     * 删除预约
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除预约", notes = "根据ID删除预约记录")
    @ApiImplicitParam(name = "id", value = "预约ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<String> delete(@PathVariable Integer id) {
        int rows = appointmentService.deleteById(id);
        if (rows > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    /**
     * 检查时间段是否可用
     */
    @GetMapping("/checkTimeSlot")
    @ApiOperation(value = "检查时间段是否可用", notes = "检查指定日期的时间段是否已被预约")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "date", value = "日期(yyyy-MM-dd)", required = true, dataType = "string", paramType = "query", example = "2024-01-01"),
            @ApiImplicitParam(name = "timeSlot", value = "时间段(如：上午、下午)", required = true, dataType = "string", paramType = "query", example = "上午"),
            @ApiImplicitParam(name = "excludeId", value = "排除的预约ID（修改时使用）", dataType = "int", paramType = "query", example = "1")
    })
    public Result<Boolean> checkTimeSlot(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @RequestParam String timeSlot,
            @RequestParam(required = false) Integer excludeId) {
        boolean available = appointmentService.checkTimeSlotAvailable(date, timeSlot, excludeId);
        return Result.success(available);
    }

    /**
     * 获取统计数据
     */
    @GetMapping("/statistics")
    @ApiOperation(value = "获取预约统计数据", notes = "获取预约相关的统计信息（总数、各状态数量等）")
    public Result<AppointmentStats> getStatistics() {
        AppointmentStats stats = appointmentService.getStatistics();
        return Result.success(stats);
    }
}