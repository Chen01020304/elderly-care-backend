package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.Family;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 家属Mapper接口
 */
@Mapper
public interface FamilyMapper {

    /**
     * 查询所有家属
     */
    List<Family> findAll();

    /**
     * 根据ID查询家属
     */
    Family findById(@Param("id") Integer id);

    /**
     * 根据老人ID查询家属
     */
    List<Family> findByElderId(@Param("elderId") Integer elderId);

    /**
     * 根据手机号查询家属（用于登录）
     */
    Family findByPhone(@Param("phone") String phone);

    /**
     * 条件查询家属
     */
    List<Family> findList(Family family);

    /**
     * 查询老人的主联系人
     */
    Family findPrimaryByElderId(@Param("elderId") Integer elderId);

    /**
     * 新增家属
     */
    int insert(Family family);

    /**
     * 修改家属
     */
    int update(Family family);

    /**
     * 更新最后登录时间
     */
    int updateLoginTime(@Param("id") Integer id);

    /**
     * 重置其他家属的非主联系人状态
     */
    int resetPrimaryByElderId(@Param("elderId") Integer elderId,
                              @Param("excludeId") Integer excludeId);

    /**
     * 删除家属
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据老人ID删除所有家属
     */
    int deleteByElderId(@Param("elderId") Integer elderId);

    /**
     * 统计老人的家属数量
     */
    int countByElderId(@Param("elderId") Integer elderId);
}