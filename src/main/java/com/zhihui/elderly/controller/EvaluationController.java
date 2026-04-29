package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.EvaluationDto;
import com.zhihui.elderly.common.EvaluationStats;
import com.zhihui.elderly.common.Result;
import com.zhihui.elderly.entity.Evaluation;
import com.zhihui.elderly.service.EvaluationService;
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
 * 评价控制器
 */
@RestController
@RequestMapping("/api/evaluation")
@CrossOrigin
@Api(tags = "评价管理接口", description = "提供评价的增删改查、回复、统计等功能")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    /**
     * 查询所有评价
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有评价", notes = "获取系统中所有的评价记录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功"),
            @ApiResponse(code = 500, message = "服务器内部错误")
    })
    public Result<List<Evaluation>> list() {
        List<Evaluation> list = evaluationService.findAll();
        return Result.success(list);
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询评价", notes = "根据评价ID获取评价详情")
    @ApiImplicitParam(name = "id", value = "评价ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<Evaluation> getById(@PathVariable Integer id) {
        Evaluation evaluation = evaluationService.findById(id);
        if (evaluation != null) {
            return Result.success(evaluation);
        } else {
            return Result.error("评价不存在");
        }
    }

    /**
     * 根据老人ID查询
     */
    @GetMapping("/elder/{elderId}")
    @ApiOperation(value = "根据老人ID查询评价", notes = "获取指定老人的所有评价记录")
    @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Evaluation>> getByElderId(@PathVariable Integer elderId) {
        List<Evaluation> list = evaluationService.findByElderId(elderId);
        return Result.success(list);
    }

    /**
     * 根据家属ID查询
     */
    @GetMapping("/family/{familyId}")
    @ApiOperation(value = "根据家属ID查询评价", notes = "获取指定家属的所有评价记录")
    @ApiImplicitParam(name = "familyId", value = "家属ID", required = true, dataType = "int", paramType = "path", example = "1")
    public Result<List<Evaluation>> getByFamilyId(@PathVariable Integer familyId) {
        List<Evaluation> list = evaluationService.findByFamilyId(familyId);
        return Result.success(list);
    }

    /**
     * 查询公开评价
     */
    @GetMapping("/public")
    @ApiOperation(value = "查询公开评价", notes = "获取所有状态为公开的评价记录")
    public Result<List<Evaluation>> getPublicList() {
        List<Evaluation> list = evaluationService.findPublicList();
        return Result.success(list);
    }

    /**
     * 查询最新评价
     */
    @GetMapping("/latest")
    @ApiOperation(value = "查询最新评价", notes = "获取最新的评价记录，默认返回10条")
    @ApiImplicitParam(name = "limit", value = "返回条数", defaultValue = "10", dataType = "int", paramType = "query", example = "10")
    public Result<List<Evaluation>> getLatest(@RequestParam(defaultValue = "10") Integer limit) {
        List<Evaluation> list = evaluationService.findLatest(limit);
        return Result.success(list);
    }

    /**
     * 查询高分评价
     */
    @GetMapping("/highScore")
    @ApiOperation(value = "查询高分评价", notes = "获取评分较高的评价记录（通常4分及以上）")
    public Result<List<Evaluation>> getHighScoreList() {
        List<Evaluation> list = evaluationService.findHighScoreList();
        return Result.success(list);
    }

    /**
     * 查询待回复评价
     */
    @GetMapping("/pendingReply")
    @ApiOperation(value = "查询待回复评价", notes = "获取所有待回复的评价记录")
    public Result<List<Evaluation>> getPendingReplyList() {
        List<Evaluation> list = evaluationService.findPendingReplyList();
        return Result.success(list);
    }

    /**
     * 条件查询
     */
    @PostMapping("/search")
    @ApiOperation(value = "条件查询评价", notes = "根据传入的评价对象条件进行查询")
    public Result<List<Evaluation>> search(@RequestBody Evaluation evaluation) {
        List<Evaluation> list = evaluationService.findList(evaluation);
        return Result.success(list);
    }

    /**
     * 提交评价（家属端）
     */
    @PostMapping("/submit")
    @ApiOperation(value = "提交评价", notes = "家属端提交新的评价")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "dto", value = "评价提交数据", required = true, dataType = "EvaluationDto", paramType = "body")
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "提交成功"),
            @ApiResponse(code = 400, message = "提交失败，参数错误或业务逻辑冲突")
    })
    public Result<Evaluation> submit(@RequestBody EvaluationDto dto) {
        try {
            Evaluation evaluation = evaluationService.submit(dto);
            return Result.success(evaluation);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 回复评价（后台）
     */
    @PostMapping("/reply")
    @ApiOperation(value = "回复评价", notes = "后台回复家属提交的评价")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "评价ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "replyContent", value = "回复内容", required = true, dataType = "string", paramType = "query", example = "感谢您的反馈，我们会继续改进"),
            @ApiImplicitParam(name = "replierId", value = "回复人ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "回复成功"),
            @ApiResponse(code = 400, message = "回复失败")
    })
    public Result<String> reply(
            @RequestParam Integer id,
            @RequestParam String replyContent,
            @RequestParam Integer replierId) {
        int rows = evaluationService.reply(id, replyContent, replierId);
        if (rows > 0) {
            return Result.success("回复成功");
        } else {
            return Result.error("回复失败");
        }
    }

    /**
     * 更新状态（显示/隐藏）
     */
    @PutMapping("/status/{id}")
    @ApiOperation(value = "更新评价状态", notes = "更新评价的显示状态（1-显示，0-隐藏）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "评价ID", required = true, dataType = "int", paramType = "path", example = "1"),
            @ApiImplicitParam(name = "status", value = "状态(0-隐藏，1-显示)", required = true, dataType = "int", paramType = "query", allowableValues = "0,1", example = "1")
    })
    public Result<String> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        int rows = evaluationService.updateStatus(id, status);
        if (rows > 0) {
            String statusText = status == 1 ? "显示" : "隐藏";
            return Result.success("已" + statusText);
        } else {
            return Result.error("操作失败");
        }
    }

    /**
     * 删除评价
     */
    @DeleteMapping("/delete/{id}")
    @ApiOperation(value = "删除评价", notes = "根据ID删除评价记录")
    @ApiImplicitParam(name = "id", value = "评价ID", required = true, dataType = "int", paramType = "path", example = "1")
    @ApiResponses({
            @ApiResponse(code = 200, message = "删除成功"),
            @ApiResponse(code = 400, message = "删除失败")
    })
    public Result<String> delete(@PathVariable Integer id) {
        int rows = evaluationService.deleteById(id);
        if (rows > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    /**
     * 获取统计数据
     */
    @GetMapping("/statistics")
    @ApiOperation(value = "获取评价统计数据", notes = "获取评价相关的统计信息（平均分、总数、各分数段数量等），可选指定老人")
    @ApiImplicitParam(name = "elderId", value = "老人ID（可选）", dataType = "int", paramType = "query", example = "1")
    public Result<EvaluationStats> getStatistics(@RequestParam(required = false) Integer elderId) {
        EvaluationStats stats = evaluationService.getStatistics(elderId);
        return Result.success(stats);
    }

    /**
     * 检查是否已评价
     */
    @GetMapping("/check")
    @ApiOperation(value = "检查是否已评价", notes = "检查指定家属是否已对指定老人进行评价")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "familyId", value = "家属ID", required = true, dataType = "int", paramType = "query", example = "1"),
            @ApiImplicitParam(name = "elderId", value = "老人ID", required = true, dataType = "int", paramType = "query", example = "1")
    })
    public Result<Boolean> checkEvaluated(
            @RequestParam Integer familyId,
            @RequestParam Integer elderId) {
        boolean hasEvaluated = evaluationService.hasEvaluated(familyId, elderId);
        return Result.success(hasEvaluated);
    }
}