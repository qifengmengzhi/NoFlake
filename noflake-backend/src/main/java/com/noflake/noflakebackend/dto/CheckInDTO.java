package com.noflake.noflakebackend.dto;
import lombok.Data;

@Data
public class CheckInDTO {
    private Long userId;
    private Long habitId;
    private String remark; // 打卡备注（可选）
}