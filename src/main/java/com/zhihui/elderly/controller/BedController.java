package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.Bed;
import com.zhihui.elderly.service.BedService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 床位控制器
 */
@RestController
@RequestMapping("/api/bed")
@CrossOrigin
@Api(tags = "床位管理接口", description = "提供床位的增删改查、分配、释放、统计等功能")
public class BedController {

    @Autowired
    private BedService bedService;

    /**
     * 查询所有床位
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有床位", notes = "获取系统中所有的床位记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<Bed>> list() {
        List<Bed> list = bedService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询床位
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询床位", notes = "根据床位ID获取床位详情")
    @ApiImplicitParam(name = "id", value = "床位ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Bed> getById(@PathVariable Integer id) {
        Bed bed = bedService.findById(id);
        if (bed != null) {
            return Result.success(bed);
        } else {
            return Result.error("床位不存在");
        }
    }

    /**
     * 条件查询床位
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询床位", notes = "根据传入的床位对象条件进行查询")
    public Result<List<Bed>> search(@RequestBody Bed bed) {
        List<Bed> list = bedService.findList(bed);
        return Result.success(list);
    }

    /**
     * 根据楼栋和楼层查询
     */
    @GetMapping("/building")
    @ApiOperation(value = "根据楼栋和楼层查询床位", notes = "获取指定楼栋和楼层的床位列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "building", value = "楼栋名称", required = true, dataType = "string", paramType = "query", example = "A栋"),
            @ApiImplicitParam(name = "floor", value = "楼层", dataType = "int", paramType = "query", example = "3")
    })
    public Result<List<Bed>> getByBuildingAndFloor(
            @RequestParam String building,
            @RequestParam(required = false) Integer floor) {
        List<Bed> list = bedService.findByBuildingAndFloor(building, floor);
        return Result.success(list);
    }

    /**
     * 查询空闲床位
     */
    @GetMapping("/available")
    @ApiOperation(value = "查询空闲床位", notes = "获取所有空闲状态的床位列表")
    public Result<List<Bed>> getAvailableBeds() {
        List<Bed> list = bedService.findAvailableBeds();
        return Result.success(list);
    }

    /**
     * 新增床位
     */
    @PostMapping("/add")
    @ApiOperation(value = "新增床位", notes = "添加新的床位记录")
    public Result<String> add(@RequestBody Bed bed) {
        int rows = bedService.insert(bed);
        if (rows > 0) {
            return Result.success("新增成功");
        } else {
            return Result.error("新增失败");
        }
    }

    /**
     * 修改床位
     */
    @PutMapping("/update")
    @ApiOperation(value = "修改床位", notes = "修改已有的床位记录")
    public Result<String> update(@RequestBody Bed bed) {
        int rows = bedService.update(bed);
        if (rows > 0) {
            return Result.success("修改成功");
        } else {
            return Result.error("修改失败");
        }
    }

    /**
     * 分配床位
     */
    @PostMapping("/assign")
    @ApiOperation(value = "分配床位", notes = "将床位分配给指定老人")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "bedId", value = "床位ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    public Result<String> assignBed(@RequestParam Integer bedId,
                                    @RequestParam Integer elderId) {
        boolean success = bedService.assignBed(bedId, elderId);
        if (success) {
            return Result.success("分配成功");
        } else {
            return Result.error("分配失败，请检查床位状态或老人状态");
        }
    }

    /**
     * 释放床位
     */
    @PostMapping("/release/{bedId}")
    @ApiOperation(value = "释放床位", notes = "释放指定床位（老人退住或更换床位时使用）")
    @ApiImplicitParam(name = "bedId", value = "床位ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<String> releaseBed(@PathVariable Integer bedId) {
        boolean success = bedService.releaseBed(bedId);
        if (success) {
            return Result.success("释放成功");
        } else {
            return Result.error("释放失败");
        }
    }

    /**
     * 更新床位状态
     */
    @PutMapping("/status")
    @ApiOperation(value = "更新床位状态", notes = "更新床位的使用状态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "床位ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "status", value = "状态(0-空闲，1-已占用，2-维修中)", required = true, dataType = "int", paramType = "query", allowableValues = "0,1,2", example = "0"),
            @ApiImplicitParam(name = "elderId", value = "老人ID", dataType = "int", paramType = "query", example = "1")
    })
    public Result<String> updateStatus(@RequestParam Integer id,
                                       @RequestParam Integer status,
                                       @RequestParam(required = false) Integer elderId) {
        int rows = bedService.updateStatus(id, status, elderId);
        if (rows > 0) {
            return Result.success("更新成功");
        } else {
            return Result.error("更新失败");
        }
    }

    /**
     * 删除床位
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除床位", notes = "根据ID删除床位记录")
    @ApiImplicitParam(name = "id", value = "床位ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<String> delete(@PathVariable Integer id) {
        int rows = bedService.deleteById(id);
        if (rows > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    /**
     * 根据老人ID查询床位
     */
    @GetMapping("/elder/{elderId}")
    @ApiOperation(value = "根据老人ID查询床位", notes = "获取指定老人当前占用的床位")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Bed> getByElderId(@PathVariable Integer elderId) {
        Bed bed = bedService.findByElderId(elderId);
        return Result.success(bed);
    }

    /**
     * 获取床位统计数据
     */
    @GetMapping("/statistics")
    @ApiOperation(value = "获取床位统计数据", notes = "获取床位相关的统计信息（总数、空闲数、占用数、维修数等）")
    public Result<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = bedService.getStatistics();
        return Result.success(stats);
    }

    /**
     * 获取所有楼栋
     */
    @GetMapping("/buildings")
    @ApiOperation(value = "获取所有楼栋", notes = "获取系统中所有的楼栋名称列表")
    public Result<List<String>> getAllBuildings() {
        List<String> buildings = bedService.getAllBuildings();
        return Result.success(buildings);
    }

    /**
     * 获取楼栋的楼层
     */
    @GetMapping("/floors")
    @ApiOperation(value = "获取楼栋的楼层", notes = "获取指定楼栋的所有楼层列表")
    @ApiImplicitParam(name = "building", value = "楼栋名称", required = true, dataType = "string", paramType = "query", example = "A栋")
    public Result<List<Integer>> getFloorsByBuilding(@RequestParam String building) {
        List<Integer> floors = bedService.getFloorsByBuilding(building);
        return Result.success(floors);
    }
}