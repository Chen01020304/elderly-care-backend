package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.Bed;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 床位Mapper接口
 */
@Mapper
public interface BedMapper {

    /**
     * 查询所有床位
     */
    List<Bed> findAll();

    /**
     * 根据ID查询床位
     */
    Bed findById(@Param("id") Integer id);

    /**
     * 根据条件查询床位
     */
    List<Bed> findList(Bed bed);

    /**
     * 根据楼栋和楼层查询床位
     */
    List<Bed> findByBuildingAndFloor(@Param("building") String building,
                                     @Param("floor") Integer floor);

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
     * 更新床位状态
     */
    int updateStatus(@Param("id") Integer id,
                     @Param("status") Integer status,
                     @Param("currentElderId") Integer currentElderId);

    /**
     * 删除床位
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据老人ID查询床位
     */
    Bed findByElderId(@Param("elderId") Integer elderId);

    /**
     * 统计各状态床位数量
     */
    int countByStatus(@Param("status") Integer status);

    /**
     * 获取所有楼栋列表
     */
    List<String> findAllBuildings();

    /**
     * 获取某楼栋的所有楼层
     */
    List<Integer> findFloorsByBuilding(@Param("building") String building);
    /**
     * 统计各状态床位数量
     */
    List<java.util.Map<String, Object>> countGroupByStatus();

    /**
     * 统计各楼栋床位数量
     */
    List<java.util.Map<String, Object>> countByBuilding();

    /**
     * 统计各楼层床位数量
     */
    List<java.util.Map<String, Object>> countByFloor();
}