package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.DashboardConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仪表盘配置Mapper接口
 */
@Mapper
public interface DashboardConfigMapper {

    /**
     * 根据ID查询
     */
    DashboardConfig selectById(@Param("id") Integer id);

    /**
     * 根据用户ID查询配置
     */
    List<DashboardConfig> selectByUserId(@Param("userId") Integer userId,
                                         @Param("userType") Integer userType);

    /**
     * 根据用户ID和组件类型查询
     */
    DashboardConfig selectByUserAndWidget(@Param("userId") Integer userId,
                                          @Param("userType") Integer userType,
                                          @Param("widgetType") String widgetType);

    /**
     * 插入配置
     */
    int insert(DashboardConfig config);

    /**
     * 更新配置
     */
    int update(DashboardConfig config);

    /**
     * 更新排序
     */
    int updateOrder(@Param("id") Integer id, @Param("widgetOrder") Integer widgetOrder);

    /**
     * 更新可见性
     */
    int updateVisibility(@Param("id") Integer id, @Param("isVisible") Integer isVisible);

    /**
     * 根据用户ID删除配置
     */
    int deleteByUserId(@Param("userId") Integer userId, @Param("userType") Integer userType);

    /**
     * 根据ID删除
     */
    int deleteById(@Param("id") Integer id);
}