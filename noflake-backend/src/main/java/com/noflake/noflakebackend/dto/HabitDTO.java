package com.noflake.noflakebackend.dto;

import lombok.Data;

/**
 * 接收前端传来的新建习惯数据
 */
@Data
public class HabitDTO {
    private Long id;             // 习惯ID
    private Long userId;         // 所属用户ID (必传)

    private String name;         // 习惯名称 (必传，如:喝水)

    private String description;  // 具体描述 (选传)

    private String icon;         // 图标 (选传，如:💧)

    private Integer targetCount; // 每日目标次数 (必传，如:8次)

    private Byte frequencyType; // 频率类型：1=每天，2=每周固定，3=每月固定 (必传)

    private String frequencyValue; // 频率值：如每周一三五存"1,3,5"；每月存"1,15" (选传)

    private String timeStart;    // 建议执行开始时间 (选传，前端传字符串，如 "08:00:00")

    private String timeEnd;      // 建议执行结束时间 (选传，前端传字符串，如 "09:00:00")

    private String tags;         // 标签 (选传，如:健康,自律)
}