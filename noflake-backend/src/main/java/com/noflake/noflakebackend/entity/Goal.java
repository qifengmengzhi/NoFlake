package com.noflake.noflakebackend.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 阶段目标表
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Getter
@Setter
@Data
@TableName("goal")
public class Goal implements Serializable {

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
     * 目标名称(如:一个月内减肥5斤)
     */
    private String name;

    /**
     * 行动计划备忘录(记录每天的具体战术)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String planDesc;

    /**
     * 截止日期(用于前端计算倒计时)
     */
    private LocalDate endDate;

    /**
     * 奖励描述(如:买一双跑鞋)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String rewardDesc;

    /**
     * 状态：0=进行中，1=已完成，2=已逾期
     */
    private Byte status;

    /**
     * 标签(用于和习惯在视觉上分类聚合)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String tags;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    // ⭐ 逻辑删除注解
    @TableLogic
    private Integer isDeleted;
}
