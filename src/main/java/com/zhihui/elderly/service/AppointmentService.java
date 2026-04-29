package com.zhihui.elderly.service;

import com.zhihui.elderly.common.AppointmentStats;
import com.zhihui.elderly.entity.Appointment;
import java.util.Date;
import java.util.List;

/**
 * 预约Service接口
 */
public interface AppointmentService {

    /**
     * 查询所有预约
     */
    List<Appointment> findAll();

    /**
     * 根据ID查询
     */
    Appointment findById(Integer id);

    /**
     * 根据老人ID查询
     */
    List<Appointment> findByElderId(Integer elderId);

    /**
     * 根据家属ID查询
     */
    List<Appointment> findByFamilyId(Integer familyId);

    /**
     * 根据状态查询
     */
    List<Appointment> findByStatus(Integer status);

    /**
     * 根据日期查询
     */
    List<Appointment> findByDate(Date appointmentDate);

    /**
     * 根据日期范围查询
     */
    List<Appointment> findByDateRange(Date startDate, Date endDate);

    /**
     * 条件查询
     */
    List<Appointment> findList(Appointment appointment);

    /**
     * 查询待审核列表
     */
    List<Appointment> findPendingList();

    /**
     * 新增预约（家属端）
     */
    Appointment add(Appointment appointment);

    /**
     * 修改预约（家属端，仅限待审核状态）
     */
    int update(Appointment appointment);

    /**
     * 审核预约（后台）
     */
    int audit(Integer id, Integer status, String remark, Integer auditorId);

    /**
     * 家属取消预约
     */
    int cancelByFamily(Integer id, Integer familyId);

    /**
     * 删除预约
     */
    int deleteById(Integer id);

    /**
     * 检查时间段是否可预约
     */
    boolean checkTimeSlotAvailable(Date appointmentDate, String timeSlot, Integer excludeId);

    /**
     * 获取统计数据
     */
    AppointmentStats getStatistics();

    /**
     * 生成预约编号
     */
    String generateAppointmentNo();
}