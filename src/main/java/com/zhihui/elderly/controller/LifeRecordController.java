package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.LifeRecord;
import com.zhihui.elderly.service.LifeRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 生活记录控制器
 */
@RestController
@RequestMapping("/api/life-record")
@CrossOrigin
@Api(tags = "生活记录管理接口", description = "提供生活记录的增删改查、时间轴、点赞、统计等功能")
public class LifeRecordController {

    @Autowired
    private LifeRecordService lifeRecordService;

    /**
     * 查询所有记录
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有生活记录", notes = "获取系统中所有的生活记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<LifeRecord>> list() {
        List<LifeRecord> list = lifeRecordService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询生活记录", notes = "根据记录ID获取生活记录详情")
    @ApiImplicitParam(name = "id", value = "记录ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<LifeRecord> getById(@PathVariable Integer id) {
        LifeRecord record = lifeRecordService.findById(id);
        if (record != null) {
            return Result.success(record);
        } else {
            return Result.error("记录不存在");
        }
    }

    /**
     * 根据老人ID查询
     */
    @GetMapping("/elder/{elderId}")
    @ApiOperation(value = "根据老人ID查询生活记录", notes = "获取指定老人的所有生活记录")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<LifeRecord>> getByElderId(@PathVariable Integer elderId) {
        List<LifeRecord> list = lifeRecordService.findByElderId(elderId);
        return Result.success(list);
    }

    /**
     * 条件查询
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询生活记录", notes = "根据传入的生活记录对象条件进行查询（支持老人ID、记录类型等字段）")
    public Result<List<LifeRecord>> search(@RequestBody LifeRecord record) {
        List<LifeRecord> list = lifeRecordService.findList(record);
        return Result.success(list);
    }

    /**
     * 查询最新记录
     */
    @GetMapping("/latest")
    @ApiOperation(value = "查询最新生活记录", notes = "获取最新的生活记录，默认返回10条")
    @ApiImplicitParam(name = "limit", value = "返回条数", defaultValue = "10", dataType = "int", paramType = "query", example = "10")
    public Result<List<LifeRecord>> getLatest(@RequestParam(defaultValue = "10") Integer limit) {
        List<LifeRecord> list = lifeRecordService.findLatest(limit);
        return Result.success(list);
    }

    /**
     * 查询老人最新记录
     */
    @GetMapping("/latest/{elderId}")
    @ApiOperation(value = "查询老人最新生活记录", notes = "获取指定老人的最新生活记录，默认返回10条")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1"),
            @ApiImplicitParam(name = "limit", value = "返回条数", defaultValue = "10", dataType = "int", paramType = "query", example = "10")
    })
    public Result<List<LifeRecord>> getLatestByElderId(
            @PathVariable Integer elderId,
            @RequestParam(defaultValue = "10") Integer limit) {
        List<LifeRecord> list = lifeRecordService.findLatestByElderId(elderId, limit);
        return Result.success(list);
    }

    /**
     * 按年月查询
     */
    @GetMapping("/timeline/{elderId}")
    @ApiOperation(value = "按年月查询生活记录", notes = "查询指定老人某年某月的所有生活记录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1"),
            @ApiImplicitParam(name = "year", value = "年份", required = true, dataType = "int", paramType = "query", example = "2024"),
            @ApiImplicitParam(name = "month", value = "月份(1-12)", required = true, dataType = "int", paramType = "query", example = "3")
    })
    public Result<List<LifeRecord>> getByYearMonth(
            @PathVariable Integer elderId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        List<LifeRecord> list = lifeRecordService.findByYearMonth(elderId, year, month);
        return Result.success(list);
    }

    /**
     * 获取时间轴（按年月分组）
     */
    @GetMapping("/timeline/group/{elderId}")
    @ApiOperation(value = "获取时间轴", notes = "获取指定老人的时间轴数据，按年月分组")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Map<String, Object>>> getTimeline(@PathVariable Integer elderId) {
        List<Map<String, Object>> timeline = lifeRecordService.getTimeline(elderId);
        return Result.success(timeline);
    }

    /**
     * 新增记录
     */
    @PostMapping("/add")
    @ApiOperation(value = "新增生活记录", notes = "发布新的生活记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "发布成功"),
            @ApiResponse(code = 400, message = "发布失败，参数错误")
    })
    public Result<String> add(@RequestBody LifeRecord record) {
        int rows = lifeRecordService.insert(record);
        if (rows > 0) {
            return Result.success("发布成功");
        } else {
            return Result.error("发布失败");
        }
    }

    /**
     * 修改记录
     */
    @PutMapping("/update")
    @ApiOperation(value = "修改生活记录", notes = "修改已有的生活记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "修改成功"),
            @ApiResponse(code = 400, message = "修改失败")
    })
    public Result<String> update(@RequestBody LifeRecord record) {
        int rows = lifeRecordService.update(record);
        if (rows > 0) {
            return Result.success("修改成功");
        } else {
            return Result.error("修改失败");
        }
    }

    /**
     * 删除记录
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除生活记录", notes = "根据ID删除生活记录")
    @ApiImplicitParam(name = "id", value = "记录ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "删除成功"),
            @ApiResponse(code = 400, message = "删除失败")
    })
    public Result<String> delete(@PathVariable Integer id) {
        int rows = lifeRecordService.deleteById(id);
        if (rows > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    /**
     * 点赞
     */
    @PostMapping("/like/{id}")
    @ApiOperation(value = "点赞", notes = "为生活记录点赞")
    @ApiImplicitParam(name = "id", value = "记录ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "点赞成功"),
            @ApiResponse(code = 400, message = "点赞失败")
    })
    public Result<String> like(@PathVariable Integer id) {
        boolean success = lifeRecordService.like(id);
        if (success) {
            return Result.success("点赞成功");
        } else {
            return Result.error("点赞失败");
        }
    }

    /**
     * 获取统计数据
     */
    @GetMapping("/statistics/{elderId}")
    @ApiOperation(value = "获取生活记录统计数据", notes = "获取指定老人的生活记录统计信息（总记录数、各类型数量等）")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Map<String, Object>> getStatistics(@PathVariable Integer elderId) {
        Map<String, Object> stats = lifeRecordService.getStatistics(elderId);
        return Result.success(stats);
    }


}