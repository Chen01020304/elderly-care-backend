package com.zhihui.elderly.service;

import com.zhihui.elderly.entity.VisitorQrcode;
import java.util.Date;
import java.util.List;
import java.util.Map;

public interface VisitorQrcodeService {
    VisitorQrcode generateQrcode(VisitorQrcode qrcode);
    VisitorQrcode getById(Integer id);
    List<VisitorQrcode> getByElderId(Integer elderId);
    List<VisitorQrcode> getActiveQrcodes(Integer elderId);
    boolean useQrcode(String qrcodeNo);
    boolean cancelQrcode(Integer id);
    List<VisitorQrcode> getByDateRange(Date startDate, Date endDate);
    Map<String, Object> getStatistics();
    String generateQrcodeImage(String content);  // 生成二维码图片
    List<VisitorQrcode> findAll(Integer elderId, String visitorPhone);
}