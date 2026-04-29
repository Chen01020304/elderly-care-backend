package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.entity.Bed;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.mapper.BedMapper;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.service.BedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 床位Service实现类
 */
@Service
public class BedServiceImpl implements BedService {

    @Autowired
    private BedMapper bedMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Override
    public List<Bed> findAll() {
        return bedMapper.findAll();
    }

    @Override
    public Bed findById(Integer id) {
        return bedMapper.findById(id);
    }

    @Override
    public List<Bed> findList(Bed bed) {
        return bedMapper.findList(bed);
    }

    @Override
    public List<Bed> findByBuildingAndFloor(String building, Integer floor) {
        return bedMapper.findByBuildingAndFloor(building, floor);
    }

    @Override
    public List<Bed> findAvailableBeds() {
        return bedMapper.findAvailableBeds();
    }

    @Override
    public int insert(Bed bed) {
        // 默认状态为空闲
        if (bed.getStatus() == null) {
            bed.setStatus(1);
        }
        return bedMapper.insert(bed);
    }

    @Override
    public int update(Bed bed) {
        return bedMapper.update(bed);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean assignBed(Integer bedId, Integer elderId) {
        // 1. 检查床位是否存在且空闲
        Bed bed = bedMapper.findById(bedId);
        if (bed == null || bed.getStatus() != 1) {
            return false;
        }

        // 2. 检查老人是否存在且在住状态
        Elder elder = elderMapper.findById(elderId);
        if (elder == null || elder.getStatus() != 1) {
            return false;
        }

        // 3. 检查老人是否已有床位
        Bed existingBed = bedMapper.findByElderId(elderId);
        if (existingBed != null) {
            return false;
        }

        // 4. 更新床位状态
        int rows = bedMapper.updateStatus(bedId, 2, elderId);
        if (rows > 0) {
            // 5. 更新老人的bed_id
            elder.setBedId(bedId);
            elderMapper.update(elder);
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean releaseBed(Integer bedId) {
        // 1. 检查床位是否存在且已入住
        Bed bed = bedMapper.findById(bedId);
        if (bed == null || bed.getStatus() != 2 || bed.getCurrentElderId() == null) {
            return false;
        }

        // 2. 更新老人的bed_id为null
        Elder elder = elderMapper.findById(bed.getCurrentElderId());
        if (elder != null) {
            elder.setBedId(null);
            elderMapper.update(elder);
        }

        // 3. 释放床位
        int rows = bedMapper.updateStatus(bedId, 1, null);
        return rows > 0;
    }

    @Override
    public int updateStatus(Integer id, Integer status, Integer elderId) {
        return bedMapper.updateStatus(id, status, elderId);
    }

    @Override
    public int deleteById(Integer id) {
        return bedMapper.deleteById(id);
    }

    @Override
    public Bed findByElderId(Integer elderId) {
        return bedMapper.findByElderId(elderId);
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", bedMapper.countByStatus(null));
        stats.put("available", bedMapper.countByStatus(1));
        stats.put("occupied", bedMapper.countByStatus(2));
        stats.put("maintenance", bedMapper.countByStatus(3));
        stats.put("cleaning", bedMapper.countByStatus(4));
        return stats;
    }

    @Override
    public List<String> getAllBuildings() {
        return bedMapper.findAllBuildings();
    }

    @Override
    public List<Integer> getFloorsByBuilding(String building) {
        return bedMapper.findFloorsByBuilding(building);
    }
}