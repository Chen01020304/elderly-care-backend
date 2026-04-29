// ElderHealthProfileService.java
package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.ElderHealthProfile;
import java.util.List;

/**
 * 老人健康档案Service接口
 */
public interface ElderHealthProfileService {

    /**
     * 根据老人ID获取健康档案列表
     */
    List<ElderHealthProfile> getByElderId(Integer elderId);

    /**
     * 根据老人ID获取最新健康档案
     */
    ElderHealthProfile getLatestByElderId(Integer elderId);

    /**
     * 根据ID获取健康档案
     */
    ElderHealthProfile getById(Integer id);

    /**
     * 保存或更新健康档案
     */
    void save(ElderHealthProfile profile);

    /**
     * 更新健康档案
     */
    boolean update(ElderHealthProfile profile);

    /**
     * 删除健康档案
     */
    boolean deleteByElderId(Integer elderId);

    /**
     * 根据ID删除
     */
    boolean deleteById(Integer id);
}