package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.Elder;
import java.util.List;

/**
 * 老人Service接口
 */
public interface ElderService {

    /**
     * 查询所有老人
     */
    List<Elder> findAll();

    /**
     * 根据ID查询老人
     */
    Elder findById(Integer id);

    /**
     * 条件查询老人
     */
    List<Elder> findList(Elder elder);

    /**
     * 新增老人
     */
    int insert(Elder elder);

    /**
     * 修改老人
     */
    int update(Elder elder);

    /**
     * 删除老人
     */
    int deleteById(Integer id);

    /**
     * 根据床位ID查询老人
     */
    Elder findByBedId(Integer bedId);
}