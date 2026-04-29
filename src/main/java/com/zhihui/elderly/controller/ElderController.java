package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.service.ElderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 老人控制器
 */
@RestController
@RequestMapping("/api/elder")
@CrossOrigin  // 允许前端跨域调用
@Api(tags = "老人管理接口", description = "提供老人的增删改查、条件查询等功能")
public class ElderController {

    @Autowired
    private ElderService elderService;

    /**
     * 查询所有老人
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有老人", notes = "获取系统中所有的老人记录", response = Result.class)
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功", response = Result.class),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<Elder>> list() {
        List<Elder> list = elderService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询老人
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询老人", notes = "根据老人ID获取老人详情", response = Result.class)
    @ApiImplicitParam(name = "id", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Elder> getById(@PathVariable Integer id) {
        Elder elder = elderService.findById(id);
        if (elder != null) {
            return Result.success(elder);
        } else {
            return Result.error("老人不存在");
        }
    }

    /**
     * 条件查询
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询老人", notes = "根据传入的老人对象条件进行查询（支持姓名、身份证号、联系电话等字段）", response = Result.class)
    @ApiImplicitParam(name = "elder", value = "老人查询条件", required = true, dataType = "Elder", paramType = "body")
    public Result<List<Elder>> search(@RequestBody Elder elder) {
        List<Elder> list = elderService.findList(elder);
        return Result.success(list);
    }

    /**
     * 新增老人
     */
    @PostMapping("/add")
    @ApiOperation(value = "新增老人", notes = "添加新的老人记录", response = Result.class)
    @ApiResponses({
            @ApiResponse(code = 200, message = "新增成功", response = Result.class),
            @ApiResponse(code = 400, message = "新增失败，参数错误或业务逻辑冲突"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    @ApiImplicitParams({
            @ApiImplicitParam(name = "elder", value = "老人信息", required = true, dataType = "Elder", paramType = "body")
    })
    public Result<String> add(@RequestBody Elder elder) {
        try {
            int rows = elderService.insert(elder);
            if (rows > 0) {
                return Result.success("新增成功");
            } else {
                return Result.error("新增失败，未插入任何数据");
            }
        } catch (DuplicateKeyException e) {
            // 捕获编号重复异常，友好提示
            return Result.error("新增失败：老人编号已存在，请更换编号后重试");
        } catch (Exception e) {
            // 捕获其他异常，打印日志并返回通用提示
            e.printStackTrace();
            return Result.error("新增失败：" + e.getMessage());
        }
    }

    /**
     * 修改老人
     */
    @PutMapping("/update")
    @ApiOperation(value = "修改老人", notes = "修改已有的老人记录", response = Result.class)
    @ApiResponses({
            @ApiResponse(code = 200, message = "修改成功", response = Result.class),
            @ApiResponse(code = 400, message = "修改失败，参数错误或业务逻辑冲突")
    })
    @ApiImplicitParams({
            @ApiImplicitParam(name = "elder", value = "老人信息", required = true, dataType = "Elder", paramType = "body")
    })
    public Result<String> update(@RequestBody Elder elder) {
        try {
            int rows = elderService.update(elder);
            if (rows > 0) {
                return Result.success("修改成功");
            } else {
                return Result.error("修改失败，未更新任何数据");
            }
        } catch (DuplicateKeyException e) {
            return Result.error("修改失败：老人编号已存在，请更换编号后重试");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改失败：" + e.getMessage());
        }
    }

    /**
     * 删除老人
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除老人", notes = "根据ID删除老人记录", response = Result.class)
    @ApiImplicitParam(name = "id", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "删除成功", response = Result.class),
            @ApiResponse(code = 400, message = "删除失败，可能该老人有关联数据")
    })
    public Result<String> delete(@PathVariable Integer id) {
        try {
            int rows = elderService.deleteById(id);
            if (rows > 0) {
                return Result.success("删除成功");
            } else {
                return Result.error("删除失败，未找到该老人或已删除");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 根据床位ID查询老人
     */
    @GetMapping("/bed/{bedId}")
    @ApiOperation(value = "根据床位ID查询老人", notes = "获取指定床位当前入住的老人信息", response = Result.class)
    @ApiImplicitParam(name = "bedId", value = "床位ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Elder> getByBedId(@PathVariable Integer bedId) {
        try {
            Elder elder = elderService.findByBedId(bedId);
            return Result.success(elder);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 健康检查接口（不显示在Swagger文档中）
     */
    @GetMapping("/health")
    @ApiIgnore  // 忽略此接口，不在Swagger文档中显示
    public String healthCheck() {
        return "ElderController is running";
    }
}