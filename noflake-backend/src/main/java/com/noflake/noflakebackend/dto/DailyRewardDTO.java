package com.noflake.noflakebackend.dto;
import lombok.Data;

@Data
public class DailyRewardDTO {
    private Long userId;
    private String dailyReward;
}