package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.LifeRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Date;
import java.util.List;

/**
 * 生活记录Mapper接口
 */
@Mapper
public interface LifeRecordMapper {

    /**
     * 查询所有记录
     */
    List<LifeRecord> findAll();

    /**
     * 根据ID查询
     */
    LifeRecord findById(@Param("id") Integer id);

    /**
     * 根据老人ID查询
     */
    List<LifeRecord> findByElderId(@Param("elderId") Integer elderId);

    /**
     * 根据老人ID和时间范围查询
     */
    List<LifeRecord> findByElderIdAndDateRange(
            @Param("elderId") Integer elderId,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate);

    /**
     * 根据类型查询
     */
    List<LifeRecord> findByType(@Param("recordType") Integer recordType);

    /**
     * 条件查询
     */
    List<LifeRecord> findList(LifeRecord record);

    /**
     * 查询最新的N条记录
     */
    List<LifeRecord> findLatest(@Param("limit") Integer limit);

    /**
     * 查询老人最新的N条记录
     */
    List<LifeRecord> findLatestByElderId(
            @Param("elderId") Integer elderId,
            @Param("limit") Integer limit);

    /**
     * 按时间轴分组查询（按年月）
     */
    List<LifeRecord> findByYearMonth(
            @Param("elderId") Integer elderId,
            @Param("year") Integer year,
            @Param("month") Integer month);

    /**
     * 新增记录
     */
    int insert(LifeRecord record);

    /**
     * 修改记录
     */
    int update(LifeRecord record);

    /**
     * 删除记录
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据老人ID删除
     */
    int deleteByElderId(@Param("elderId") Integer elderId);

    /**
     * 增加点赞数
     */
    int increaseLike(@Param("id") Integer id);

    /**
     * 增加评论数
     */
    int increaseComment(@Param("id") Integer id);

    /**
     * 统计老人记录数量
     */
    int countByElderId(@Param("elderId") Integer elderId);

    /**
     * 统计各类型记录数量
     */
    List<RecordTypeCount> countByType(@Param("elderId") Integer elderId);

    /**
     * 内部类：类型统计
     * 使用public字段，避免getter/setter警告
     */
    class RecordTypeCount {
        public Integer recordType;
        public Integer count;

        // 无参构造（MyBatis需要）
        public RecordTypeCount() {}
    }
}