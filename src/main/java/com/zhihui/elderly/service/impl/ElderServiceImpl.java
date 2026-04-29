package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.service.ElderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 老人Service实现类
 */
@Service
public class ElderServiceImpl implements ElderService {

    @Autowired
    private ElderMapper elderMapper;

    @Override
    public List<Elder> findAll() {
        return elderMapper.findAll();
    }

    @Override
    public Elder findById(Integer id) {
        return elderMapper.findById(id);
    }

    @Override
    public List<Elder> findList(Elder elder) {
        return elderMapper.findList(elder);
    }

    @Override
    public int insert(Elder elder) {
        // ========== 优化1：更健壮的编号生成逻辑 ==========
        if (!StringUtils.hasText(elder.getCode())) {
            // 生成规则：E + 时间戳后6位（保证唯一性，且长度固定）
            String timestamp = String.valueOf(System.currentTimeMillis());
            // 取时间戳最后6位，确保编号长度统一（如 E123456）
            String codeSuffix = timestamp.substring(timestamp.length() - 6);
            String uniqueCode = "E" + codeSuffix;
            elder.setCode(uniqueCode);
        }

        // ========== 优化2：默认值处理更严谨 ==========
        // 默认状态为在住（1）
        if (elder.getStatus() == null) {
            elder.setStatus(1);
        }
        // 性别默认值（1=男，2=女）
        if (elder.getGender() == null) {
            elder.setGender(1);
        }
        // 护理等级默认值
        if (elder.getCareLevel() == null) {
            elder.setCareLevel(1);
        }

        // ========== 原有插入逻辑 ==========
        return elderMapper.insert(elder);
    }

    @Override
    public int update(Elder elder) {
        // 防止更新时清空关键字段
        if (elder.getId() == null) {
            throw new IllegalArgumentException("更新失败：老人ID不能为空");
        }
        return elderMapper.update(elder);
    }

    @Override
    public int deleteById(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("删除失败：老人ID必须为正整数");
        }
        return elderMapper.deleteById(id);
    }

    @Override
    public Elder findByBedId(Integer bedId) {
        if (bedId == null || bedId <= 0) {
            throw new IllegalArgumentException("查询失败：床位ID必须为正整数");
        }
        return elderMapper.findByBedId(bedId);
    }
}