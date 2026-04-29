package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.Elder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 老人Mapper接口
 */
@Mapper
public interface ElderMapper {

    /**
     * 查询所有老人
     */
    List<Elder> findAll();

    /**
     * 根据ID查询老人
     */
    Elder findById(@Param("id") Integer id);

    /**
     * 根据条件查询老人
     */
    List<Elder> findList(Elder elder);

    /**
     * 新增老人
     */
    int insert(Elder elder);

    /**
     * 修改老人
     */
    int update(Elder elder);

    /**
     * 删除老人（逻辑删除）
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据床位ID查询老人
     */
    Elder findByBedId(@Param("bedId") Integer bedId);

    /**
     * 统计所有老人数量（未逻辑删除）
     */
    int countAll();

    /**
     * 统计在住老人数量
     */
    int countLiving();

    /**
     * 统计离院老人数量
     */
    int countDischarged();

    /**
     * 按护理等级统计老人数量
     */
    List<java.util.Map<String, Object>> countByCareLevel();

}