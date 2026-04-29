package com.zhihui.elderly.controller;

import com.zhihui.elderly.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin
public class UploadController {

    @Value("${file.upload.path:/uploads/}")
    private String uploadPath;

    // 注意：这个URL应该是前端能直接访问的路径
    @Value("${file.access.url:/uploads/}")
    private String accessUrl;

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("文件不能为空");
        }

        try {
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFileName = UUID.randomUUID().toString().replace("-", "") + suffix;
            String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
            String fullPath = uploadPath + datePath;

            File dir = new File(fullPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File destFile = new File(dir, newFileName);
            file.transferTo(destFile);

            // 返回相对路径（前端会拼接 baseURL）
            // 例如：/uploads/2026/04/22/xxx.jpg
            String url = accessUrl + datePath + "/" + newFileName;
            return Result.success(url);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}