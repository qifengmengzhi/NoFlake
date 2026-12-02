package com.noflake.noflakebackend.mapper;

import com.noflake.noflakebackend.entity.CheckInRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 全局打卡流水表 Mapper 接口
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
public interface CheckInRecordMapper extends BaseMapper<CheckInRecord> {

    // 1. 近30天打卡趋势（折线图）
    // 日期字符串格式：DATE_FORMAT 转换，保证前端 ECharts 能直接识别
    @Select("SELECT DATE_FORMAT(check_date, '%Y-%m-%d') as date, COUNT(*) as count FROM check_in_record " +
            "WHERE user_id = #{userId} AND biz_type = 1 " +
            "AND check_date >= DATE_SUB(CURDATE(), INTERVAL 30 DAY) " +
            "GROUP BY check_date ORDER BY check_date")
    List<Map<String, Object>> getTrendData(@Param("userId") Long userId);

    // 2. 各习惯打卡占比（饼图用）
    // 返回 name(名字), value(次数), isDeleted(是否已删除：0未删，1已删)
    @Select("SELECT h.name as name, COUNT(r.id) as value, h.is_deleted as isDeleted " +
            "FROM check_in_record r " +
            "LEFT JOIN habit h ON r.biz_id = h.id " +
            "WHERE r.user_id = #{userId} AND r.biz_type = 1 " +
            "GROUP BY r.biz_id, h.name, h.is_deleted")
    List<Map<String, Object>> getPieData(@Param("userId") Long userId);

    // 3. 日历热力图数据（热力图）
    @Select("SELECT DATE_FORMAT(check_date, '%Y-%m-%d') as date, COUNT(*) as count FROM check_in_record " +
            "WHERE user_id = #{userId} AND biz_type = 1 " +
            "GROUP BY check_date")
    List<Map<String, Object>> getHeatMapData(@Param("userId") Long userId);

    // 4. 单习惯日历热力图数据（热力图）
    @Select("SELECT DATE_FORMAT(check_date, '%Y-%m-%d') as date, COUNT(*) as count " +
            "FROM check_in_record " +
            "WHERE user_id = #{userId} AND biz_type = 1 AND biz_id = #{habitId} " +
            "GROUP BY check_date")
    List<Map<String, Object>> getSingleHabitHeatData(
            @Param("userId") Long userId,
            @Param("habitId") Long habitId
    );

}
