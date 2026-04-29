package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.Evaluation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 评价Mapper接口
 */
@Mapper
public interface EvaluationMapper {

    /**
     * 查询所有评价
     */
    List<Evaluation> findAll();

    /**
     * 根据ID查询
     */
    Evaluation findById(@Param("id") Integer id);

    /**
     * 根据老人ID查询
     */
    List<Evaluation> findByElderId(@Param("elderId") Integer elderId);

    /**
     * 根据家属ID查询
     */
    List<Evaluation> findByFamilyId(@Param("familyId") Integer familyId);

    /**
     * 查询公开评价（状态为1）
     */
    List<Evaluation> findPublicList();

    /**
     * 查询最新评价
     */
    List<Evaluation> findLatest(@Param("limit") Integer limit);

    /**
     * 查询高分评价（平均分>=4）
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
     * 新增评价
     */
    int insert(Evaluation evaluation);

    /**
     * 回复评价
     */
    int reply(
            @Param("id") Integer id,
            @Param("replyContent") String replyContent,
            @Param("replierId") Integer replierId);

    /**
     * 更新状态（显示/隐藏）
     */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /**
     * 删除评价
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 统计老人评价数量
     */
    int countByElderId(@Param("elderId") Integer elderId);

    /**
     * 统计家属评价数量
     */
    int countByFamilyId(@Param("familyId") Integer familyId);

    /**
     * 获取评价统计数据
     */
    Map<String, Object> getStatistics(@Param("elderId") Integer elderId);

    /**
     * 获取评分分布
     */
    List<ScoreDistribution> getScoreDistribution(@Param("elderId") Integer elderId);

    /**
     * 内部类：评分分布
     */
    class ScoreDistribution {
        public Integer scoreLevel;  // 1-5星
        public Integer count;       // 数量

        public ScoreDistribution() {}
    }

    /**
     * 统计某时间段内的评价数量
     */
    int countByDateRange(@Param("startDate") java.util.Date startDate,
                         @Param("endDate") java.util.Date endDate);

    /**
     * 按日期分组统计评价数量（用于趋势图）
     */
    List<java.util.Map<String, Object>> countGroupByDate(@Param("startDate") java.util.Date startDate,
                                                         @Param("endDate") java.util.Date endDate);
}