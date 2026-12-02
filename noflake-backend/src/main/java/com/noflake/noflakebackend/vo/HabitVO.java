package com.noflake.noflakebackend.vo;

import lombok.Data;
import java.time.LocalTime;

@Data
public class HabitVO {
    private Long id;
    private String name;
    private String icon;
    private Integer targetCount;
    private Byte frequencyType;
    private String tags;
    private LocalTime timeStart;
    private LocalTime timeEnd;

    // ⭐ 记录今天已经打卡了几次
    private Integer todayCount;
}