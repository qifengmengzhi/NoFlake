package com.noflake.noflakebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.noflake.noflakebackend.dto.CheckInDTO;
import com.noflake.noflakebackend.entity.CheckInRecord;
import com.noflake.noflakebackend.entity.Habit;
import com.noflake.noflakebackend.service.ICheckInRecordService;
import com.noflake.noflakebackend.service.IHabitService;
import com.noflake.noflakebackend.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/checkin")
public class CheckInRecordController {

    @Autowired
    private ICheckInRecordService checkInRecordService;

    @Autowired
    private IHabitService habitService;

    // 核心打卡接口
    @PostMapping("/do")
    public Result<?> doCheckIn(@RequestBody CheckInDTO dto) {

        // 1. 查一下这个习惯的目标次数（比如喝水是8次）
        Habit habit = habitService.getById(dto.getHabitId());
        if (habit == null) {
            return Result.error("习惯不存在！");
        }

        // 2. 获取今天日期，去流水表里查今天已经打了几次
        LocalDate today = LocalDate.now();
        LambdaQueryWrapper<CheckInRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckInRecord::getBizId, dto.getHabitId())
                .eq(CheckInRecord::getCheckDate, today)
                .eq(CheckInRecord::getBizType, 1); // 加上类型过滤;
        long todayCount = checkInRecordService.count(wrapper);

        // 3. 业务校验：如果已经达到目标次数，就不让打了
        if (todayCount >= habit.getTargetCount()) {
            return Result.error("今天已经达标啦，不要贪杯哦！");
        }

        // 4. 校验通过，组装打卡流水记录，准备入库
        CheckInRecord record = new CheckInRecord();
        record.setUserId(dto.getUserId());
        record.setBizId(dto.getHabitId());
        record.setBizType((byte) 1);              // 标记为习惯打卡
        record.setCheckDate(today);
        record.setCheckTime(LocalDateTime.now());
        record.setRemark(dto.getRemark());

        // 5. 保存到数据库
        boolean success = checkInRecordService.save(record);

        if (success) {
            // 6. 打卡成功后，把最新的进度返回给前端，让前端画鸽子飞走的动画
            Map<String, Object> data = new HashMap<>();
            data.put("currentCount", todayCount + 1); // 最新次数
            data.put("targetCount", habit.getTargetCount()); // 目标次数
            data.put("isCompleted", (todayCount + 1) >= habit.getTargetCount()); // 是否全部完成

            return Result.success("打卡成功！", data);
        }

        return Result.error("打卡失败，请重试");
    }
}