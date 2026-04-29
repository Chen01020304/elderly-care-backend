// ElderHealthProfileServiceImpl.java
package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.entity.ElderHealthProfile;
import com.zhihui.elderly.mapper.ElderHealthProfileMapper;
import com.zhihui.elderly.service.ElderHealthProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ElderHealthProfileServiceImpl implements ElderHealthProfileService {

    @Autowired
    private ElderHealthProfileMapper elderHealthProfileMapper;

    @Override
    public List<ElderHealthProfile> getByElderId(Integer elderId) {
        return elderHealthProfileMapper.selectByElderId(elderId);
    }

    @Override
    public ElderHealthProfile getLatestByElderId(Integer elderId) {
        return elderHealthProfileMapper.selectLatestByElderId(elderId);
    }

    @Override
    public ElderHealthProfile getById(Integer id) {
        return elderHealthProfileMapper.selectById(id);
    }

    @Override
    public void save(ElderHealthProfile profile) {
        if (profile.getHeight() != null && profile.getWeight() != null) {
            double heightM = profile.getHeight().doubleValue() / 100;
            double bmiValue = profile.getWeight().doubleValue() / (heightM * heightM);
            profile.setBmi(BigDecimal.valueOf(bmiValue).setScale(1, BigDecimal.ROUND_HALF_UP));
        }
        elderHealthProfileMapper.upsert(profile);
    }

    @Override
    public boolean update(ElderHealthProfile profile) {
        return elderHealthProfileMapper.update(profile) > 0;
    }

    @Override
    public boolean deleteByElderId(Integer elderId) {
        return elderHealthProfileMapper.deleteByElderId(elderId) > 0;
    }

    @Override
    public boolean deleteById(Integer id) {
        return elderHealthProfileMapper.deleteById(id) > 0;
    }
}