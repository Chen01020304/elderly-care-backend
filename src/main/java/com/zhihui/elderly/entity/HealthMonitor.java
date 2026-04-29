package com.zhihui.elderly.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
public class HealthMonitor {
    private Integer id;
    private Integer elderId;
    private String monitorType;
    private String monitorValue;
    private String unit;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date monitorTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date recordTime;

    private Integer recorderId;
    private String recorderName;
    private String notes;
    private Integer isAbnormal;
}