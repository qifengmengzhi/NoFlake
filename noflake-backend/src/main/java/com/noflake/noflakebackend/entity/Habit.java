package com.noflake.noflakebackend.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 日常习惯表
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Getter
@Setter
@Data
@TableName("habit")
public class Habit implements Serializable {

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
     * 习惯名称(如:喝水/跳帕梅拉)
     */
    private String name;

    /**
     * 习惯图标(Emoji或图标类名)
     */
    private String icon;

    /**
     * 具体描述(如:空腹喝温水)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String description;

    /**
     * 每日目标次数(如喝水8次)
     */
    private Integer targetCount;

    /**
     * 频率类型：1=每天，2=每周固定，3=每月固定
     */
    private Byte frequencyType;

    /**
     * 频率值：如每周一三五存"1,3,5"；每月存"1,15"
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String frequencyValue;

    /**
     * 建议执行开始时间
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private LocalTime timeStart;

    /**
     * 建议执行结束时间
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private LocalTime timeEnd;

    /**
     * 标签(逗号分隔,如:健康,减肥)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String tags;

    /**
     * 排序权重(用于前端长按拖拽排序)
     */
    private Integer sortOrder;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    // ⭐ 逻辑删除注解
    @TableLogic
    private Integer isDeleted;
}
