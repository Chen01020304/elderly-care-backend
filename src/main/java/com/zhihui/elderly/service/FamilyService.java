package com.zhihui.elderly.service;

import com.zhihui.elderly.common.LoginDto;
import com.zhihui.elderly.common.LoginVo;
import com.zhihui.elderly.entity.Family;
import java.util.List;

/**
 * 家属Service接口
 */
public interface FamilyService {

    /**
     * 查询所有家属
     */
    List<Family> findAll();

    /**
     * 根据ID查询家属
     */
    Family findById(Integer id);

    /**
     * 根据老人ID查询家属
     */
    List<Family> findByElderId(Integer elderId);

    /**
     * 条件查询家属
     */
    List<Family> findList(Family family);

    /**
     * 家属登录
     */
    LoginVo login(LoginDto loginDto);

    /**
     * 新增家属
     */
    int insert(Family family);

    /**
     * 修改家属
     */
    int update(Family family);

    /**
     * 删除家属
     */
    int deleteById(Integer id);

    /**
     * 根据老人ID删除所有家属
     */
    int deleteByElderId(Integer elderId);

    /**
     * 设置主联系人
     */
    boolean setPrimary(Integer familyId, Integer elderId);
}