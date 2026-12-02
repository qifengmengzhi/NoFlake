package com.noflake.noflakebackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 全局打卡流水表
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Getter
@Setter
@Data
@TableName("check_in_record")
public class CheckInRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 关联业务ID(习惯ID 或 目标ID)
     */
    private Long bizId;

    /**
     * 业务类型：1=习惯打卡，2=目标完成
     */
    private Byte bizType;

    /**
     * 打卡日期(如2023-11-24，用于热力图聚合)
     */
    private LocalDate checkDate;

    /**
     * 具体打卡时间(用于排序和撤销)
     */
    private LocalDateTime checkTime;

    /**
     * 打卡备注(如:今天喝了冰美式)
     */
    private String remark;
}
