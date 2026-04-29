package com.zhihui.elderly.mapper;

import com.zhihui.elderly.common.AppointmentStats;
import com.zhihui.elderly.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Date;
import java.util.List;

/**
 * 预约Mapper接口
 */
@Mapper
public interface AppointmentMapper {

    /**
     * 查询所有预约
     */
    List<Appointment> findAll();

    /**
     * 根据ID查询
     */
    Appointment findById(@Param("id") Integer id);

    /**
     * 根据预约编号查询
     */
    Appointment findByNo(@Param("appointmentNo") String appointmentNo);

    /**
     * 根据老人ID查询
     */
    List<Appointment> findByElderId(@Param("elderId") Integer elderId);

    /**
     * 根据家属ID查询
     */
    List<Appointment> findByFamilyId(@Param("familyId") Integer familyId);

    /**
     * 根据状态查询
     */
    List<Appointment> findByStatus(@Param("status") Integer status);

    /**
     * 根据日期查询
     */
    List<Appointment> findByDate(@Param("appointmentDate") Date appointmentDate);

    /**
     * 根据日期范围查询
     */
    List<Appointment> findByDateRange(
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate);

    /**
     * 条件查询
     */
    List<Appointment> findList(Appointment appointment);

    /**
     * 检查时间段是否已被预约
     */
    int checkTimeSlotConflict(
            @Param("appointmentDate") Date appointmentDate,
            @Param("timeSlot") String timeSlot,
            @Param("excludeId") Integer excludeId);

    /**
     * 查询待审核列表
     */
    List<Appointment> findPendingList();

    /**
     * 查询待审核数量
     */
    int countPending();

    /**
     * 新增预约
     */
    int insert(Appointment appointment);

    /**
     * 修改预约
     */
    int update(Appointment appointment);

    /**
     * 更新状态
     */
    int updateStatus(
            @Param("id") Integer id,
            @Param("status") Integer status,
            @Param("auditRemark") String auditRemark,
            @Param("auditorId") Integer auditorId);

    /**
     * 取消预约（家属操作）
     */
    int cancelByFamily(@Param("id") Integer id, @Param("familyId") Integer familyId);

    /**
     * 删除预约
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 统计各状态数量
     */
    AppointmentStats countByStatus();

    /**
     * 统计老人预约数量
     */
    int countByElderId(@Param("elderId") Integer elderId);

    /**
     * 统计家属预约数量
     */
    int countByFamilyId(@Param("familyId") Integer familyId);

    /**
     * 统计某时间段内的预约数量
     */
    int countByDateRange(@Param("startDate") java.util.Date startDate,
                         @Param("endDate") java.util.Date endDate);

    /**
     * 按日期分组统计预约数量（用于趋势图）
     */
    List<java.util.Map<String, Object>> countGroupByDate(@Param("startDate") java.util.Date startDate,
                                                         @Param("endDate") java.util.Date endDate);
}