package com.zhihui.elderly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 智慧养老系统启动类
 */
@SpringBootApplication
public class ElderlyApplication {
    public static void main(String[] args) {
        SpringApplication.run(ElderlyApplication.class, args);
        System.out.println("========================================");
        System.out.println("  智慧养老系统启动成功！");
        System.out.println("  接口地址: http://localhost:8081");
        System.out.println("========================================");
    }
}