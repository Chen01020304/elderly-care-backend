package com.zhihui.elderly.service.impl;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.zhihui.elderly.entity.Elder;
import com.zhihui.elderly.entity.VisitorQrcode;
import com.zhihui.elderly.mapper.ElderMapper;
import com.zhihui.elderly.mapper.VisitorQrcodeMapper;
import com.zhihui.elderly.service.VisitorQrcodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class VisitorQrcodeServiceImpl implements VisitorQrcodeService {

    @Autowired
    private VisitorQrcodeMapper qrcodeMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Value("${file.upload.path:./uploads/}")
    private String uploadPath;

    private static final String QRCODE_PREFIX = "V";

    @Override
    @Transactional
    public VisitorQrcode generateQrcode(VisitorQrcode qrcode) {
        // 生成二维码编号
        String qrcodeNo = generateQrcodeNo();
        qrcode.setQrcodeNo(qrcodeNo);

        // 设置过期时间（当天24点）
        Calendar cal = Calendar.getInstance();
        cal.setTime(qrcode.getVisitDate());
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        qrcode.setExpireTime(cal.getTime());

        // 默认状态为有效
        qrcode.setStatus(1);

        // 生成二维码图片
        String qrcodeUrl = generateQrcodeImage(qrcodeNo);
        qrcode.setQrcodeUrl(qrcodeUrl);

        // 查询老人信息
        Elder elder = elderMapper.findById(qrcode.getElderId());
        if (elder != null) {
            qrcode.setElderName(elder.getName());
            qrcode.setElderCode(elder.getCode());
        }

        qrcodeMapper.insert(qrcode);
        return qrcode;
    }

    private String generateQrcodeNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = sdf.format(new Date());
        String random = String.format("%04d", new Random().nextInt(10000));
        return QRCODE_PREFIX + timestamp + random;
    }

    @Override
    public String generateQrcodeImage(String content) {
        try {
            String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
            String fullPath = uploadPath + "qrcodes/" + datePath;
            File dir = new File(fullPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = content + ".png";
            String filePath = fullPath + "/" + fileName;

            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);

            BitMatrix bitMatrix = new MultiFormatWriter().encode(
                    content, BarcodeFormat.QR_CODE, 300, 300, hints);

            Path path = Paths.get(filePath);
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);

            return "/uploads/qrcodes/" + datePath + "/" + fileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public VisitorQrcode getById(Integer id) {
        return qrcodeMapper.findById(id);
    }

    @Override
    public List<VisitorQrcode> getByElderId(Integer elderId) {
        return qrcodeMapper.findByElderId(elderId);
    }

    @Override
    public List<VisitorQrcode> getActiveQrcodes(Integer elderId) {
        return qrcodeMapper.findActiveByElderId(elderId);
    }

    @Override
    @Transactional
    public boolean useQrcode(String qrcodeNo) {
        VisitorQrcode qrcode = qrcodeMapper.findByNo(qrcodeNo);
        if (qrcode == null || qrcode.getStatus() != 1) {
            return false;
        }
        Date now = new Date();
        if (now.after(qrcode.getExpireTime())) {
            qrcodeMapper.updateStatus(qrcode.getId(), 3, null);
            return false;
        }
        qrcodeMapper.updateStatus(qrcode.getId(), 2, now);
        return true;
    }

    @Override
    @Transactional
    public boolean cancelQrcode(Integer id) {
        return qrcodeMapper.updateStatus(id, 4, null) > 0;
    }

    @Override
    public List<VisitorQrcode> getByDateRange(Date startDate, Date endDate) {
        return qrcodeMapper.findByDateRange(startDate, endDate);
    }

    @Override
    public List<VisitorQrcode> findAll(Integer elderId, String visitorPhone) {
        return qrcodeMapper.findAll(elderId, visitorPhone);
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", qrcodeMapper.countByStatus(null));
        stats.put("active", qrcodeMapper.countByStatus(1));
        stats.put("used", qrcodeMapper.countByStatus(2));
        stats.put("expired", qrcodeMapper.countByStatus(3));
        stats.put("cancelled", qrcodeMapper.countByStatus(4));
        return stats;
    }

    // 定时任务：每天凌晨过期失效二维码
    @Scheduled(cron = "0 0 0 * * ?")
    public void expireInvalidQrcodes() {
        qrcodeMapper.expireInvalidQrcodes();
    }
}