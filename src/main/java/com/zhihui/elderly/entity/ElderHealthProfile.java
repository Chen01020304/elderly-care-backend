// ElderHealthProfile.java
package com.zhihui.elderly.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ElderHealthProfile {
    private Integer id;
    private Integer elderId;
    private String bloodType;
    private BigDecimal height;
    private BigDecimal weight;
    private BigDecimal bmi;
    private String allergies;
    private String chronicDiseases;
    private String surgicalHistory;
    private String familyHistory;
    private String smokingHistory;
    private String drinkingHistory;
    private String exerciseHabit;
    private String dietPreference;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String emergencyContactRelation;
    private String primaryDoctor;
    private String primaryHospital;
    private Date updateTime;
}