package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.common.EvaluationDto;
import com.zhihui.elderly.common.EvaluationStats;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.entity.Evaluation;
import com.zhihui.elderly.entity.Family;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.mapper.EvaluationMapper;
import com.zhihui.elderly.mapper.FamilyMapper;
import com.zhihui.elderly.service.EvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;  // 添加这个导入

/**
 * 评价Service实现类
 */
@Service
public class EvaluationServiceImpl implements EvaluationService {

    @Autowired
    private EvaluationMapper evaluationMapper;

    @Autowired
    private FamilyMapper familyMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Override
    public List<Evaluation> findAll() {
        List<Evaluation> list = evaluationMapper.findAll();
        processImageList(list);
        return list;
    }

    @Override
    public Evaluation findById(Integer id) {
        Evaluation evaluation = evaluationMapper.findById(id);
        if (evaluation != null) {
            // 修改这里：List.of → Collections.singletonList
            processImageList(Collections.singletonList(evaluation));
        }
        return evaluation;
    }

    @Override
    public List<Evaluation> findByElderId(Integer elderId) {
        List<Evaluation> list = evaluationMapper.findByElderId(elderId);
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findByFamilyId(Integer familyId) {
        List<Evaluation> list = evaluationMapper.findByFamilyId(familyId);
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findPublicList() {
        List<Evaluation> list = evaluationMapper.findPublicList();
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findLatest(Integer limit) {
        List<Evaluation> list = evaluationMapper.findLatest(limit);
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findHighScoreList() {
        List<Evaluation> list = evaluationMapper.findHighScoreList();
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findPendingReplyList() {
        List<Evaluation> list = evaluationMapper.findPendingReplyList();
        processImageList(list);
        return list;
    }

    @Override
    public List<Evaluation> findList(Evaluation evaluation) {
        List<Evaluation> list = evaluationMapper.findList(evaluation);
        processImageList(list);
        return list;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Evaluation submit(EvaluationDto dto) {
        // 1. 检查是否已评价
        if (hasEvaluated(dto.getFamilyId(), dto.getElderId())) {
            throw new RuntimeException("您已经评价过该老人");
        }

        // 2. 查询家属和老人信息
        Family family = familyMapper.findById(dto.getFamilyId());
        if (family == null) {
            throw new RuntimeException("家属不存在");
        }

        Elder elder = elderMapper.findById(dto.getElderId());
        if (elder == null) {
            throw new RuntimeException("老人不存在");
        }

        // 3. 计算平均分
        BigDecimal sum = BigDecimal.ZERO;
        sum = sum.add(BigDecimal.valueOf(dto.getNursingScore()));
        sum = sum.add(BigDecimal.valueOf(dto.getMealScore()));
        sum = sum.add(BigDecimal.valueOf(dto.getEnvironmentScore()));
        sum = sum.add(BigDecimal.valueOf(dto.getActivityScore()));
        BigDecimal avgScore = sum.divide(BigDecimal.valueOf(4), 1, RoundingMode.HALF_UP);

        // 4. 创建评价对象
        Evaluation evaluation = new Evaluation();
        evaluation.setElderId(dto.getElderId());
        evaluation.setFamilyId(dto.getFamilyId());
        evaluation.setFamilyName(family.getName());
        evaluation.setNursingScore(dto.getNursingScore());
        evaluation.setMealScore(dto.getMealScore());
        evaluation.setEnvironmentScore(dto.getEnvironmentScore());
        evaluation.setActivityScore(dto.getActivityScore());
        evaluation.setAvgScore(avgScore);
        evaluation.setContent(dto.getContent());
        evaluation.setIsAnonymous(dto.getIsAnonymous() ? 1 : 0);
        evaluation.setStatus(1); // 默认显示

        // 5. 处理图片
        if (dto.getImages() != null && dto.getImages().length > 0) {
            evaluation.setImages(String.join(",", dto.getImages()));
        }

        // 6. 保存
        evaluationMapper.insert(evaluation);

        return evaluation;
    }

    @Override
    public int reply(Integer id, String replyContent, Integer replierId) {
        return evaluationMapper.reply(id, replyContent, replierId);
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        return evaluationMapper.updateStatus(id, status);
    }

    @Override
    public int deleteById(Integer id) {
        return evaluationMapper.deleteById(id);
    }

    @Override
    public EvaluationStats getStatistics(Integer elderId) {
        EvaluationStats stats = new EvaluationStats();

        // 1. 获取统计数据
        Map<String, Object> data = evaluationMapper.getStatistics(elderId);
        if (data != null) {
            stats.setTotal(data.get("total") != null ? ((Number) data.get("total")).intValue() : 0);
            stats.setAvgScore(data.get("avgScore") != null ? (BigDecimal) data.get("avgScore") : BigDecimal.ZERO);
            stats.setAvgNursingScore(data.get("avgNursingScore") != null ? (BigDecimal) data.get("avgNursingScore") : BigDecimal.ZERO);
            stats.setAvgMealScore(data.get("avgMealScore") != null ? (BigDecimal) data.get("avgMealScore") : BigDecimal.ZERO);
            stats.setAvgEnvironmentScore(data.get("avgEnvironmentScore") != null ? (BigDecimal) data.get("avgEnvironmentScore") : BigDecimal.ZERO);
            stats.setAvgActivityScore(data.get("avgActivityScore") != null ? (BigDecimal) data.get("avgActivityScore") : BigDecimal.ZERO);
            stats.setThisMonth(data.get("thisMonth") != null ? ((Number) data.get("thisMonth")).intValue() : 0);
            stats.setPendingReply(data.get("pendingReply") != null ? ((Number) data.get("pendingReply")).intValue() : 0);
            Object positiveRate = data.get("positiveRate");
            stats.setPositiveRate(positiveRate != null ? positiveRate.toString() + "%" : "0%");
        } else {
            // 初始化默认值
            stats.setTotal(0);
            stats.setAvgScore(BigDecimal.ZERO);
            stats.setAvgNursingScore(BigDecimal.ZERO);
            stats.setAvgMealScore(BigDecimal.ZERO);
            stats.setAvgEnvironmentScore(BigDecimal.ZERO);
            stats.setAvgActivityScore(BigDecimal.ZERO);
            stats.setThisMonth(0);
            stats.setPendingReply(0);
            stats.setPositiveRate("0%");
        }

//        // 2. 获取评分分布
//        List<EvaluationMapper.ScoreDistribution> distribution = evaluationMapper.getScoreDistribution(elderId);
//        Map<Integer, Integer> distMap = new HashMap<>();
//        if (distribution != null) {
//            for (EvaluationMapper.ScoreDistribution sd : distribution) {
//                // 根据你的字段名选择下面其中一行：
//                // 如果用了方案一（有 getter）：
//                distMap.put(sd.getScoreLevel(), sd.getCount());
//                // 如果用了方案二（直接访问字段）：
//                // distMap.put(sd.scoreLevel, sd.count);
//            }
//        }
//        stats.setScoreDistribution(distMap);

        return stats;
    }
    @Override
    public boolean hasEvaluated(Integer familyId, Integer elderId) {
        Evaluation evaluation = new Evaluation();
        evaluation.setFamilyId(familyId);
        evaluation.setElderId(elderId);
        List<Evaluation> list = evaluationMapper.findList(evaluation);
        return !list.isEmpty();
    }

    /**
     * 处理图片：将逗号分隔的字符串转为数组
     */
    private void processImageList(List<Evaluation> evaluations) {
        for (Evaluation evaluation : evaluations) {
            if (evaluation.getImages() != null && !evaluation.getImages().isEmpty()) {
                evaluation.setImageList(evaluation.getImages().split(","));
            } else {
                evaluation.setImageList(new String[0]);
            }
        }
    }
}