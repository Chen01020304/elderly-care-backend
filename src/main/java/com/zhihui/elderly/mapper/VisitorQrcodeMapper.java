package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.VisitorQrcode;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface VisitorQrcodeMapper {

    /**
     * 插入二维码
     */
    int insert(VisitorQrcode qrcode);

    /**
     * 根据ID查询
     */
    VisitorQrcode findById(@Param("id") Integer id);

    /**
     * 根据编号查询
     */
    VisitorQrcode findByNo(@Param("qrcodeNo") String qrcodeNo);

    /**
     * 根据老人ID查询所有二维码
     */
    List<VisitorQrcode> findByElderId(@Param("elderId") Integer elderId);

    /**
     * 根据老人ID查询有效二维码（状态=1）
     */
    List<VisitorQrcode> findActiveByElderId(@Param("elderId") Integer elderId);

    /**
     * 查询所有二维码
     */
    List<VisitorQrcode> findAll(@Param("elderId") Integer elderId, @Param("visitorPhone") String visitorPhone);

    /**
     * 根据日期范围查询
     */
    List<VisitorQrcode> findByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 更新状态
     */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status, @Param("useTime") Date useTime);

    /**
     * 统计各状态数量
     */
    int countByStatus(@Param("status") Integer status);

    /**
     * 过期失效二维码
     */
    int expireInvalidQrcodes();
}