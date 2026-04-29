package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.ElderHealthProfile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ElderHealthProfileMapper {

    // 查询老人的所有健康档案（返回列表）
    List<ElderHealthProfile> selectByElderId(@Param("elderId") Integer elderId);

    // 查询最新一条
    ElderHealthProfile selectLatestByElderId(@Param("elderId") Integer elderId);

    // 根据ID查询单条
    ElderHealthProfile selectById(@Param("id") Integer id);

    // 插入或更新
    int upsert(ElderHealthProfile profile);

    // 更新
    int update(ElderHealthProfile profile);

    // 根据老人ID删除
    int deleteByElderId(@Param("elderId") Integer elderId);

    // 根据ID删除
    int deleteById(@Param("id") Integer id);
}