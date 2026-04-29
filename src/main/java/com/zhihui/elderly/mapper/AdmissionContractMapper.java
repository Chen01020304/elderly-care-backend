package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.AdmissionContract;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 入住签约Mapper接口
 */
@Mapper
public interface AdmissionContractMapper {

    // ========== 原有的 select 方法 ==========
    AdmissionContract selectById(@Param("id") Integer id);
    AdmissionContract selectByContractNo(@Param("contractNo") String contractNo);
    List<AdmissionContract> selectByElderId(@Param("elderId") Integer elderId);
    List<AdmissionContract> selectByStatus(@Param("status") Integer status);
    List<AdmissionContract> selectExpiringSoon(@Param("days") Integer days);
    List<AdmissionContract> selectList(AdmissionContract contract);
    AdmissionContract selectActiveByElderId(@Param("elderId") Integer elderId);
    int insert(AdmissionContract contract);
    int update(AdmissionContract contract);
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    int terminate(@Param("id") Integer id,
                  @Param("terminationReason") String terminationReason,
                  @Param("terminationDate") Date terminationDate);
    int deleteById(@Param("id") Integer id);

    // ========== 新增 find 方法（供 Service 调用）==========

    AdmissionContract findById(@Param("id") Integer id);

    AdmissionContract findByContractNo(@Param("contractNo") String contractNo);

    List<AdmissionContract> findByElderId(@Param("elderId") Integer elderId);

    List<AdmissionContract> findByStatus(@Param("status") Integer status);

    List<AdmissionContract> findExpiringSoon(@Param("days") Integer days);

    List<AdmissionContract> findList(AdmissionContract contract);

    AdmissionContract findActiveByElderId(@Param("elderId") Integer elderId);
}