package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.MoveOutApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Mapper
public interface MoveOutApplicationMapper {

    // ========== 原有的 select 方法 ==========
    MoveOutApplication selectById(@Param("id") Integer id);
    MoveOutApplication selectByApplicationNo(@Param("applicationNo") String applicationNo);
    List<MoveOutApplication> selectByElderId(@Param("elderId") Integer elderId);
    List<MoveOutApplication> selectByStatus(@Param("status") Integer status);
    List<MoveOutApplication> selectPendingList();
    int insert(MoveOutApplication application);
    int update(MoveOutApplication application);
    int audit(@Param("id") Integer id,
              @Param("status") Integer status,
              @Param("auditorId") Integer auditorId,
              @Param("auditRemark") String auditRemark);
    int cancel(@Param("id") Integer id);
    int complete(@Param("id") Integer id,
                 @Param("actualMoveOutDate") Date actualMoveOutDate,
                 @Param("refundAmount") BigDecimal refundAmount);
    int deleteById(@Param("id") Integer id);

    // ========== 新增 find 方法 ==========
    MoveOutApplication findById(@Param("id") Integer id);
    MoveOutApplication findByApplicationNo(@Param("applicationNo") String applicationNo);
    List<MoveOutApplication> findByElderId(@Param("elderId") Integer elderId);
    List<MoveOutApplication> findByStatus(@Param("status") Integer status);
    List<MoveOutApplication> findPendingList();
}