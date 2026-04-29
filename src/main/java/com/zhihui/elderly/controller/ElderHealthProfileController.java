// ElderHealthProfileController.java
package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.ElderHealthProfile;
import com.zhihui.elderly.service.ElderHealthProfileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elder-health-profile")
@CrossOrigin
@Api(tags = "老人健康档案")
public class ElderHealthProfileController {

    @Autowired
    private ElderHealthProfileService profileService;

    // 获取老人健康档案列表（改为返回列表）
    @GetMapping("/{elderId}")
    @ApiOperation("获取老人健康档案列表")
    public Result<List<ElderHealthProfile>> getByElderId(@PathVariable Integer elderId) {
        List<ElderHealthProfile> profiles = profileService.getByElderId(elderId);
        return Result.success(profiles);
    }

    // 获取最新一条健康档案
    @GetMapping("/{elderId}/latest")
    @ApiOperation("获取最新健康档案")
    public Result<ElderHealthProfile> getLatestByElderId(@PathVariable Integer elderId) {
        ElderHealthProfile profile = profileService.getLatestByElderId(elderId);
        return Result.success(profile);
    }

    @PostMapping("/save")
    @ApiOperation("保存/更新健康档案")
    public Result<String> save(@RequestBody ElderHealthProfile profile) {
        profileService.save(profile);
        return Result.success("保存成功");
    }
}