package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.common.AppointmentStats;
import com.zhihui.elderly.entity.Appointment;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.entity.Family;
import com.zhihui.elderly.mapper.AppointmentMapper;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.mapper.FamilyMapper;
import com.zhihui.elderly.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 预约Service实现类
 */
@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Autowired
    private FamilyMapper familyMapper;

    @Override
    public List<Appointment> findAll() {
        return appointmentMapper.findAll();
    }

    @Override
    public Appointment findById(Integer id) {
        return appointmentMapper.findById(id);
    }

    @Override
    public List<Appointment> findByElderId(Integer elderId) {
        return appointmentMapper.findByElderId(elderId);
    }

    @Override
    public List<Appointment> findByFamilyId(Integer familyId) {
        return appointmentMapper.findByFamilyId(familyId);
    }

    @Override
    public List<Appointment> findByStatus(Integer status) {
        return appointmentMapper.findByStatus(status);
    }

    @Override
    public List<Appointment> findByDate(Date appointmentDate) {
        return appointmentMapper.findByDate(appointmentDate);
    }

    @Override
    public List<Appointment> findByDateRange(Date startDate, Date endDate) {
        return appointmentMapper.findByDateRange(startDate, endDate);
    }

    @Override
    public List<Appointment> findList(Appointment appointment) {
        return appointmentMapper.findList(appointment);
    }

    @Override
    public List<Appointment> findPendingList() {
        return appointmentMapper.findPendingList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Appointment add(Appointment appointment) {
        // 1. 检查时间段是否可用
        if (!checkTimeSlotAvailable(appointment.getAppointmentDate(),
                appointment.getTimeSlot(), null)) {
            throw new RuntimeException("该时间段已被预约，请选择其他时间");
        }

        // 2. 生成预约编号
        appointment.setAppointmentNo(generateAppointmentNo());

        // 3. 默认状态为待审核
        if (appointment.getStatus() == null) {
            appointment.setStatus(0);
        }

        // 4. 默认探视人数为1
        if (appointment.getVisitorCount() == null) {
            appointment.setVisitorCount(1);
        }

        // 5. 查询家属和老人信息（确保存在）
        Family family = familyMapper.findById(appointment.getFamilyId());
        if (family == null) {
            throw new RuntimeException("家属不存在");
        }

        Elder elder = elderMapper.findById(appointment.getElderId());
        if (elder == null) {
            throw new RuntimeException("老人不存在");
        }

        // 6. 设置家属信息
        appointment.setFamilyName(family.getName());
        appointment.setFamilyPhone(family.getPhone());

        // 7. 保存
        appointmentMapper.insert(appointment);
        return appointment;
    }

    @Override
    public int update(Appointment appointment) {
        // 检查状态是否为待审核
        Appointment old = appointmentMapper.findById(appointment.getId());
        if (old == null || old.getStatus() != 0) {
            throw new RuntimeException("只有待审核的预约可以修改");
        }

        // 检查时间段是否冲突
        if (!checkTimeSlotAvailable(appointment.getAppointmentDate(),
                appointment.getTimeSlot(), appointment.getId())) {
            throw new RuntimeException("该时间段已被预约，请选择其他时间");
        }

        return appointmentMapper.update(appointment);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int audit(Integer id, Integer status, String remark, Integer auditorId) {
        // 检查预约状态
        Appointment appointment = appointmentMapper.findById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        if (appointment.getStatus() != 0) {
            throw new RuntimeException("该预约已处理，不能重复审核");
        }

        // 如果是通过，检查时间段是否还有空位（防止并发）
        if (status == 1) {
            int conflict = appointmentMapper.checkTimeSlotConflict(
                    appointment.getAppointmentDate(),
                    appointment.getTimeSlot(),
                    id);
            if (conflict > 0) {
                throw new RuntimeException("该时间段已被其他预约占用，请重新选择");
            }
        }

        return appointmentMapper.updateStatus(id, status, remark, auditorId);
    }

    @Override
    public int cancelByFamily(Integer id, Integer familyId) {
        return appointmentMapper.cancelByFamily(id, familyId);
    }

    @Override
    public int deleteById(Integer id) {
        return appointmentMapper.deleteById(id);
    }

    @Override
    public boolean checkTimeSlotAvailable(Date appointmentDate, String timeSlot, Integer excludeId) {
        int count = appointmentMapper.checkTimeSlotConflict(appointmentDate, timeSlot, excludeId);
        return count == 0;
    }

    @Override
    public AppointmentStats getStatistics() {
        return appointmentMapper.countByStatus();
    }

    @Override
    public String generateAppointmentNo() {
        // 格式：Y + 年月日 + 4位序号
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());

        // 查询当天最大序号
        List<Appointment> todayList = appointmentMapper.findByDate(new Date());
        int maxSeq = 0;
        for (Appointment a : todayList) {
            String no = a.getAppointmentNo();
            if (no != null && no.length() > 9) {
                try {
                    int seq = Integer.parseInt(no.substring(9));
                    if (seq > maxSeq) {
                        maxSeq = seq;
                    }
                } catch (NumberFormatException e) {
                    // ignore
                }
            }
        }

        String seqStr = String.format("%04d", maxSeq + 1);
        return "Y" + dateStr + seqStr;
    }
}