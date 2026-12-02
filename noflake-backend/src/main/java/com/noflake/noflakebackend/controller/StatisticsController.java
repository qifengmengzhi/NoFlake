package com.noflake.noflakebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.noflake.noflakebackend.entity.CheckInRecord;
import com.noflake.noflakebackend.mapper.CheckInRecordMapper;
import com.noflake.noflakebackend.service.ICheckInRecordService;
import com.noflake.noflakebackend.service.IStatisticsService;
import com.noflake.noflakebackend.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private CheckInRecordMapper checkInRecordMapper;
    @Autowired
    private IStatisticsService statisticsService;
    @Autowired
    private ICheckInRecordService checkInRecordService;

    // 1. 折线图数据
    @GetMapping("/trend")
    public Result<?> getTrend(@RequestParam Long userId) {
        return Result.success(checkInRecordMapper.getTrendData(userId));
    }

    // 2. 饼图数据
    @GetMapping("/pie")
    public Result<?> getPie(@RequestParam Long userId) {
        return Result.success(checkInRecordMapper.getPieData(userId));
    }

    // 3. 热力图数据
    @GetMapping("/heatmap")
    public Result<?> getHeatMap(@RequestParam Long userId) {
        return Result.success(checkInRecordMapper.getHeatMapData(userId));
    }

    // 4. 获取单个习惯的热力图数据
    @GetMapping("/heatmap/single")
    public Result<?> getSingleHabitHeatMap(@RequestParam Long userId, @RequestParam Long habitId) {
        return Result.success(checkInRecordMapper.getSingleHabitHeatData(userId, habitId));
    }

    // 5. 首页顶部数字卡片（累计打卡、连续天数）
    @GetMapping("/summary")
    public Result<?> getSummary(@RequestParam Long userId) {
        // 1. 累计总打卡次数
        LambdaQueryWrapper<CheckInRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckInRecord::getUserId, userId)
                .eq(CheckInRecord::getBizType, 1);

        long totalCount = checkInRecordService.count(wrapper);

        // 2. 当前连续打卡天数
        int currentStreak = statisticsService.calculateCurrentStreak(userId);

        Map<String, Object> data = new HashMap<>();
        data.put("totalCheckIns", totalCount);
        data.put("currentStreak", currentStreak);

        return Result.success(data);
    }
}