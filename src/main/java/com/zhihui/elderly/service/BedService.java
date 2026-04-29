package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.Bed;
import java.util.List;
import java.util.Map;

/**
 * 床位Service接口
 */
public interface BedService {

    /**
     * 查询所有床位
     */
    List<Bed> findAll();

    /**
     * 根据ID查询床位
     */
    Bed findById(Integer id);

    /**
     * 条件查询床位
     */
    List<Bed> findList(Bed bed);

    /**
     * 根据楼栋和楼层查询床位
     */
    List<Bed> findByBuildingAndFloor(String building, Integer floor);

    /**
     * 查询空闲床位
     */
    List<Bed> findAvailableBeds();

    /**
     * 新增床位
     */
    int insert(Bed bed);

    /**
     * 修改床位
     */
    int update(Bed bed);

    /**
     * 分配床位（给老人入住）
     */
    boolean assignBed(Integer bedId, Integer elderId);

    /**
     * 释放床位（老人离院）
     */
    boolean releaseBed(Integer bedId);

    /**
     * 更新床位状态
     */
    int updateStatus(Integer id, Integer status, Integer elderId);

    /**
     * 删除床位
     */
    int deleteById(Integer id);

    /**
     * 根据老人ID查询床位
     */
    Bed findByElderId(Integer elderId);

    /**
     * 获取床位统计数据
     */
    Map<String, Object> getStatistics();

    /**
     * 获取所有楼栋
     */
    List<String> getAllBuildings();

    /**
     * 获取楼栋的楼层
     */
    List<Integer> getFloorsByBuilding(String building);
}