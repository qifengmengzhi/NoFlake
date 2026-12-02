package com.noflake.noflakebackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.noflake.noflakebackend.entity.CheckInRecord;
import com.noflake.noflakebackend.mapper.CheckInRecordMapper;
import com.noflake.noflakebackend.service.IStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

    @Autowired
    private CheckInRecordMapper checkInRecordMapper;

    @Override
    public int calculateCurrentStreak(Long userId) {
        LambdaQueryWrapper<CheckInRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckInRecord::getUserId, userId)
                .eq(CheckInRecord::getBizType, 1);

        List<CheckInRecord> records = checkInRecordMapper.selectList(wrapper);

        Set<LocalDate> checkDates = records.stream()
                .map(CheckInRecord::getCheckDate)
                .collect(Collectors.toSet());

        int streak = 0;
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        if (!checkDates.contains(today) && !checkDates.contains(yesterday)) {
            return 0;
        }

        LocalDate currentCheckDate = checkDates.contains(today) ? today : yesterday;
        while (checkDates.contains(currentCheckDate)) {
            streak++;
            currentCheckDate = currentCheckDate.minusDays(1);
        }
        return streak;
    }
}