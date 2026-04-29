package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.entity.LifeRecord;
import com.zhihui.elderly.mapper.LifeRecordMapper;
import com.zhihui.elderly.service.LifeRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 生活记录Service实现类
 */
@Service
public class LifeRecordServiceImpl implements LifeRecordService {

    @Autowired
    private LifeRecordMapper lifeRecordMapper;

    @Override
    public List<LifeRecord> findAll() {
        List<LifeRecord> list = lifeRecordMapper.findAll();
        processImageList(list);
        return list;
    }

    @Override
    public LifeRecord findById(Integer id) {
        LifeRecord record = lifeRecordMapper.findById(id);
        if (record != null) {
            processImageList(Collections.singletonList(record));
        }
        return record;
    }

    @Override
    public List<LifeRecord> findByElderId(Integer elderId) {
        List<LifeRecord> list = lifeRecordMapper.findByElderId(elderId);
        processImageList(list);
        return list;
    }

    @Override
    public List<LifeRecord> findByElderIdAndDateRange(Integer elderId, Date startDate, Date endDate) {
        List<LifeRecord> list = lifeRecordMapper.findByElderIdAndDateRange(elderId, startDate, endDate);
        processImageList(list);
        return list;
    }

    @Override
    public List<LifeRecord> findList(LifeRecord record) {
        List<LifeRecord> list = lifeRecordMapper.findList(record);
        processImageList(list);
        return list;
    }

    @Override
    public List<LifeRecord> findLatest(Integer limit) {
        List<LifeRecord> list = lifeRecordMapper.findLatest(limit);
        processImageList(list);
        return list;
    }

    @Override
    public List<LifeRecord> findLatestByElderId(Integer elderId, Integer limit) {
        List<LifeRecord> list = lifeRecordMapper.findLatestByElderId(elderId, limit);
        processImageList(list);
        return list;
    }

    @Override
    public List<LifeRecord> findByYearMonth(Integer elderId, Integer year, Integer month) {
        List<LifeRecord> list = lifeRecordMapper.findByYearMonth(elderId, year, month);
        processImageList(list);
        return list;
    }

    @Override
    public int insert(LifeRecord record) {
        // 处理图片
        if (record.getImageList() != null && record.getImageList().length > 0) {
            record.setImages(String.join(",", record.getImageList()));
        }

        // 默认发生时间为当前时间
        if (record.getRecordTime() == null) {
            record.setRecordTime(new Date());
        }

        // 初始化点赞和评论数
        record.setLikeCount(0);
        record.setCommentCount(0);

        return lifeRecordMapper.insert(record);
    }

    @Override
    public int update(LifeRecord record) {
        // 处理图片
        if (record.getImageList() != null && record.getImageList().length > 0) {
            record.setImages(String.join(",", record.getImageList()));
        }
        return lifeRecordMapper.update(record);
    }

    @Override
    public int deleteById(Integer id) {
        return lifeRecordMapper.deleteById(id);
    }

    @Override
    public int deleteByElderId(Integer elderId) {
        return lifeRecordMapper.deleteByElderId(elderId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean like(Integer id) {
        int rows = lifeRecordMapper.increaseLike(id);
        return rows > 0;
    }

    @Override
    public List<Map<String, Object>> getTimeline(Integer elderId) {
        // 获取该老人的所有记录
        List<LifeRecord> records = lifeRecordMapper.findByElderId(elderId);

        // 按年月分组
        Map<String, List<LifeRecord>> grouped = records.stream()
                .collect(Collectors.groupingBy(r -> {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(r.getRecordTime());
                    return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1);
                }));

        // 转换为前端需要的格式
        List<Map<String, Object>> timeline = new ArrayList<>();
        for (Map.Entry<String, List<LifeRecord>> entry : grouped.entrySet()) {
            Map<String, Object> item = new HashMap<>();
            item.put("yearMonth", entry.getKey());
            item.put("count", entry.getValue().size());
            item.put("records", entry.getValue());
            timeline.add(item);
        }

        // 按年月倒序
        timeline.sort((a, b) -> b.get("yearMonth").toString().compareTo(a.get("yearMonth").toString()));

        return timeline;
    }

    @Override
    public Map<String, Object> getStatistics(Integer elderId) {
        Map<String, Object> stats = new HashMap<>();

        // 总记录数
        stats.put("total", lifeRecordMapper.countByElderId(elderId));

        // 各类型统计 - 使用public字段直接访问
        List<LifeRecordMapper.RecordTypeCount> typeCounts = lifeRecordMapper.countByType(elderId);
        Map<Integer, Integer> typeStats = new HashMap<>();
        for (LifeRecordMapper.RecordTypeCount tc : typeCounts) {
            typeStats.put(tc.recordType, tc.count);  // 直接访问public字段，没有警告
        }
        stats.put("byType", typeStats);

        // 最近7天记录数
        Calendar cal = Calendar.getInstance();
        Date endDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, -7);
        Date startDate = cal.getTime();

        List<LifeRecord> recent = lifeRecordMapper.findByElderIdAndDateRange(elderId, startDate, endDate);
        stats.put("recent7Days", recent.size());

        return stats;
    }

    /**
     * 处理图片：将逗号分隔的字符串转为数组
     */
    private void processImageList(List<LifeRecord> records) {
        for (LifeRecord record : records) {
            if (record.getImages() != null && !record.getImages().isEmpty()) {
                record.setImageList(record.getImages().split(","));
            } else {
                record.setImageList(new String[0]);
            }
        }
    }
}