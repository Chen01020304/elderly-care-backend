package com.zhihui.elderly.service;

import com.zhihui.elderly.common.EvaluationDto;
import com.zhihui.elderly.common.EvaluationStats;
import com.zhihui.elderly.entity.Evaluation;
import java.util.List;

/**
 * 评价Service接口
 */
public interface EvaluationService {

    /**
     * 查询所有评价
     */
    List<Evaluation> findAll();

    /**
     * 根据ID查询
     */
    Evaluation findById(Integer id);

    /**
     * 根据老人ID查询
     */
    List<Evaluation> findByElderId(Integer elderId);

    /**
     * 根据家属ID查询
     */
    List<Evaluation> findByFamilyId(Integer familyId);

    /**
     * 查询公开评价
     */
    List<Evaluation> findPublicList();

    /**
     * 查询最新评价
     */
    List<Evaluation> findLatest(Integer limit);

    /**
     * 查询高分评价
     */
    List<Evaluation> findHighScoreList();

    /**
     * 查询待回复评价
     */
    List<Evaluation> findPendingReplyList();

    /**
     * 条件查询
     */
    List<Evaluation> findList(Evaluation evaluation);

    /**
     * 提交评价（家属端）
     */
    Evaluation submit(EvaluationDto dto);

    /**
     * 回复评价（后台）
     */
    int reply(Integer id, String replyContent, Integer replierId);

    /**
     * 更新状态（显示/隐藏）
     */
    int updateStatus(Integer id, Integer status);

    /**
     * 删除评价
     */
    int deleteById(Integer id);

    /**
     * 获取统计数据
     */
    EvaluationStats getStatistics(Integer elderId);

    /**
     * 检查家属是否已评价
     */
    boolean hasEvaluated(Integer familyId, Integer elderId);
}