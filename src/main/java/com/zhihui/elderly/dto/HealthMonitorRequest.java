package com.zhihui.elderly.dto;

import lombok.Data;

@Data
public class HealthMonitorRequest {
    private Integer elderId;
    private String monitorType;
    private String monitorValue;
    private String monitorTime;  // 用 String 接收
    private String notes;
    private Integer recorderId;
    private String recorderName;
}