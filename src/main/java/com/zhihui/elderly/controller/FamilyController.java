package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.LoginDto;
import com.zhihui.elderly.common.LoginVo;
import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.Family;
import com.zhihui.elderly.service.FamilyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 家属控制器
 */
@RestController
@RequestMapping("/api/family")
@CrossOrigin
@Api(tags = "家属管理接口", description = "提供家属的增删改查、登录、主联系人设置等功能")
public class FamilyController {

    @Autowired
    private FamilyService familyService;

    /**
     * 查询所有家属
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有家属", notes = "获取系统中所有的家属记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<Family>> list() {
        List<Family> list = familyService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询家属", notes = "根据家属ID获取家属详情")
    @ApiImplicitParam(name = "id", value = "家属ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Family> getById(@PathVariable Integer id) {
        Family family = familyService.findById(id);
        if (family != null) {
            return Result.success(family);
        } else {
            return Result.error("家属不存在");
        }
    }

    /**
     * 根据老人ID查询
     */
    @GetMapping("/elder/{elderId}")
    @ApiOperation(value = "根据老人ID查询家属", notes = "获取指定老人的所有家属记录")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Family>> getByElderId(@PathVariable Integer elderId) {
        List<Family> list = familyService.findByElderId(elderId);
        return Result.success(list);
    }

    /**
     * 条件查询
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询家属", notes = "根据传入的家属对象条件进行查询（支持姓名、手机号、关系等字段）")
    public Result<List<Family>> search(@RequestBody Family family) {
        List<Family> list = familyService.findList(family);
        return Result.success(list);
    }

    /**
     * 家属登录
     */
    @PostMapping("/login")
    @ApiOperation(value = "家属登录", notes = "家属端登录接口，使用手机号和密码登录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginDto", value = "登录信息", required = true, dataType = "LoginDto", paramType = "body")
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "登录成功，返回用户信息和token"),
            @ApiResponse(code = 400, message = "手机号或密码错误")
    })
    public Result<LoginVo> login(@RequestBody LoginDto loginDto) {
        LoginVo vo = familyService.login(loginDto);
        if (vo != null) {
            return Result.success(vo);
        } else {
            return Result.error("手机号或密码错误");
        }
    }

    /**
     * 新增家属
     */
    @PostMapping("/add")
    @ApiOperation(value = "新增家属", notes = "添加新的家属记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "新增成功"),
            @ApiResponse(code = 400, message = "新增失败，参数错误或手机号已存在")
    })
    public Result<String> add(@RequestBody Family family) {
        try {
            int rows = familyService.insert(family);
            if (rows > 0) {
                return Result.success("新增成功");
            } else {
                return Result.error("新增失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改家属
     */
    @PutMapping("/update")
    @ApiOperation(value = "修改家属", notes = "修改已有的家属记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "修改成功"),
            @ApiResponse(code = 400, message = "修改失败，参数错误或手机号已被占用")
    })
    public Result<String> update(@RequestBody Family family) {
        try {
            int rows = familyService.update(family);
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
     * 删除家属
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除家属", notes = "根据ID删除家属记录")
    @ApiImplicitParam(name = "id", value = "家属ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "删除成功"),
            @ApiResponse(code = 400, message = "删除失败")
    })
    public Result<String> delete(@PathVariable Integer id) {
        int rows = familyService.deleteById(id);
        if (rows > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    /**
     * 根据老人ID删除所有家属
     */
    @DeleteMapping("/deleteByElder/{elderId}")
    @ApiOperation(value = "根据老人ID删除所有家属", notes = "删除指定老人的所有家属记录")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "删除成功，返回删除条数"),
            @ApiResponse(code = 400, message = "删除失败")
    })
    public Result<String> deleteByElderId(@PathVariable Integer elderId) {
        int rows = familyService.deleteByElderId(elderId);
        return Result.success("删除成功，共删除" + rows + "条记录");
    }

    /**
     * 设置主联系人
     */
    @PostMapping("/setPrimary")
    @ApiOperation(value = "设置主联系人", notes = "设置指定老人的主联系人（每个老人只能有一个主联系人）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "familyId", value = "家属ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "设置成功"),
            @ApiResponse(code = 400, message = "设置失败")
    })
    public Result<String> setPrimary(@RequestParam Integer familyId,
                                     @RequestParam Integer elderId) {
        boolean success = familyService.setPrimary(familyId, elderId);
        if (success) {
            return Result.success("设置成功");
        } else {
            return Result.error("设置失败");
        }
    }
}