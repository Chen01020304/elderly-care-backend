package com.zhihui.elderly.service.impl;

import com.zhihui.elderly.common.LoginDto;
import com.zhihui.elderly.common.LoginVo;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.entity.Family;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.mapper.FamilyMapper;
import com.zhihui.elderly.service.FamilyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import java.util.List;

/**
 * 家属Service实现类
 */
@Service
public class FamilyServiceImpl implements FamilyService {

    @Autowired
    private FamilyMapper familyMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Override
    public List<Family> findAll() {
        return familyMapper.findAll();
    }

    @Override
    public Family findById(Integer id) {
        return familyMapper.findById(id);
    }

    @Override
    public List<Family> findByElderId(Integer elderId) {
        return familyMapper.findByElderId(elderId);
    }

    @Override
    public List<Family> findList(Family family) {
        return familyMapper.findList(family);
    }

    @Override
    public LoginVo login(LoginDto loginDto) {
        // 1. 根据手机号查询
        Family family = familyMapper.findByPhone(loginDto.getPhone());
        if (family == null) {
            return null;
        }

        // 2. 验证密码（MD5加密）
        String encryptedPwd = DigestUtils.md5DigestAsHex(loginDto.getPassword().getBytes());
        if (!encryptedPwd.equals(family.getPassword())) {
            return null;
        }

        // 3. 更新登录时间
        familyMapper.updateLoginTime(family.getId());

        // 4. 查询老人信息
        Elder elder = elderMapper.findById(family.getElderId());

        // 5. 组装返回结果
        LoginVo vo = new LoginVo();
        vo.setId(family.getId());
        vo.setName(family.getName());
        vo.setPhone(family.getPhone());
        vo.setElderId(family.getElderId());
        vo.setElderName(elder != null ? elder.getName() : null);
        vo.setRelation(family.getRelation());
        vo.setIsPrimary(family.getIsPrimary());
        vo.setAvatar(family.getAvatar());

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insert(Family family) {
        // 1. 检查手机号是否已存在
        Family exist = familyMapper.findByPhone(family.getPhone());
        if (exist != null) {
            throw new RuntimeException("手机号已存在");
        }

        // 2. 密码加密（MD5）
        if (family.getPassword() != null) {
            String encryptedPwd = DigestUtils.md5DigestAsHex(family.getPassword().getBytes());
            family.setPassword(encryptedPwd);
        }

        // 3. 默认状态正常
        if (family.getStatus() == null) {
            family.setStatus(1);
        }

        // 4. 如果是主联系人，重置其他家属
        if (family.getIsPrimary() != null && family.getIsPrimary() == 1) {
            familyMapper.resetPrimaryByElderId(family.getElderId(), -1);
        }

        return familyMapper.insert(family);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int update(Family family) {
        // 1. 查询原数据
        Family old = familyMapper.findById(family.getId());
        if (old == null) {
            throw new RuntimeException("家属不存在");
        }

        // 2. 如果修改了手机号，检查是否已存在
        if (family.getPhone() != null && !family.getPhone().equals(old.getPhone())) {
            Family exist = familyMapper.findByPhone(family.getPhone());
            if (exist != null) {
                throw new RuntimeException("手机号已存在");
            }
        }

        // 3. 如果修改了密码，加密
        if (family.getPassword() != null) {
            String encryptedPwd = DigestUtils.md5DigestAsHex(family.getPassword().getBytes());
            family.setPassword(encryptedPwd);
        }

        // 4. 如果是设置为主联系人，重置其他家属
        if (family.getIsPrimary() != null && family.getIsPrimary() == 1) {
            familyMapper.resetPrimaryByElderId(
                    family.getElderId() != null ? family.getElderId() : old.getElderId(),
                    family.getId()
            );
        }

        return familyMapper.update(family);
    }

    @Override
    public int deleteById(Integer id) {
        return familyMapper.deleteById(id);
    }

    @Override
    public int deleteByElderId(Integer elderId) {
        return familyMapper.deleteByElderId(elderId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean setPrimary(Integer familyId, Integer elderId) {
        // 1. 重置该老人的所有家属为非主联系人
        familyMapper.resetPrimaryByElderId(elderId, familyId);

        // 2. 设置指定家属为主联系人
        Family family = new Family();
        family.setId(familyId);
        family.setIsPrimary(1);
        int rows = familyMapper.update(family);

        return rows > 0;
    }
}