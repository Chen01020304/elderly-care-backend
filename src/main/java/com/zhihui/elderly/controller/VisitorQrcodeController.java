package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.VisitorQrcode;
import com.zhihui.elderly.service.VisitorQrcodeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visitor-qrcode")
@CrossOrigin
@Api(tags = "访客二维码管理")
public class VisitorQrcodeController {

    @Autowired
    private VisitorQrcodeService qrcodeService;

    @PostMapping("/generate")
    @ApiOperation("生成访客二维码")
    public Result<VisitorQrcode> generate(@RequestBody VisitorQrcode qrcode) {
        try {
            VisitorQrcode result = qrcodeService.generateQrcode(qrcode);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("生成失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @ApiOperation("获取二维码详情")
    public Result<VisitorQrcode> getById(@PathVariable Integer id) {
        VisitorQrcode qrcode = qrcodeService.getById(id);
        return qrcode != null ? Result.success(qrcode) : Result.error("二维码不存在");
    }

    @GetMapping("/elder/{elderId}")
    @ApiOperation("获取老人的所有二维码")
    public Result<List<VisitorQrcode>> getByElderId(@PathVariable Integer elderId) {
        return Result.success(qrcodeService.getByElderId(elderId));
    }

    @GetMapping("/elder/{elderId}/active")
    @ApiOperation("获取老人的有效二维码")
    public Result<List<VisitorQrcode>> getActive(@PathVariable Integer elderId) {
        return Result.success(qrcodeService.getActiveQrcodes(elderId));
    }

    @PostMapping("/use/{qrcodeNo}")
    @ApiOperation("使用二维码（扫码核销）")
    public Result<String> useQrcode(@PathVariable String qrcodeNo) {
        boolean success = qrcodeService.useQrcode(qrcodeNo);
        return success ? Result.success("核销成功") : Result.error("二维码无效或已过期");
    }

    @PostMapping("/cancel/{id}")
    @ApiOperation("取消二维码")
    public Result<String> cancel(@PathVariable Integer id) {
        boolean success = qrcodeService.cancelQrcode(id);
        return success ? Result.success("已取消") : Result.error("取消失败");
    }

    @GetMapping("/list")
    @ApiOperation("获取所有二维码列表")
    public Result<List<VisitorQrcode>> list(
            @RequestParam(required = false) Integer elderId,
            @RequestParam(required = false) String visitorPhone) {
        List<VisitorQrcode> list = qrcodeService.findAll(elderId, visitorPhone);
        return Result.success(list);
    }

    @GetMapping("/statistics")
    @ApiOperation("获取二维码统计数据")
    public Result<Map<String, Object>> getStatistics() {
        return Result.success(qrcodeService.getStatistics());
    }
}