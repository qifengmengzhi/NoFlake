package com.noflake.noflakebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.noflake.noflakebackend.dto.HabitDTO;
import com.noflake.noflakebackend.entity.CheckInRecord;
import com.noflake.noflakebackend.entity.Habit;
import com.noflake.noflakebackend.service.ICheckInRecordService;
import com.noflake.noflakebackend.service.IHabitService;
import com.noflake.noflakebackend.vo.HabitVO;
import com.noflake.noflakebackend.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 日常习惯表 前端控制器
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@RestController
@RequestMapping("/api/habit")
public class HabitController {

    @Autowired
    private IHabitService habitService;
    @Autowired
    private ICheckInRecordService checkInRecordService;

    // 新建习惯接口
    @PostMapping
    public Result<?> addHabit(@RequestBody HabitDTO habitDTO) {
        // 1. 把 DTO 转换成 Entity
        Habit habit = new Habit();
        habit.setUserId(habitDTO.getUserId());
        habit.setName(habitDTO.getName());
        habit.setTargetCount(habitDTO.getTargetCount());
        habit.setFrequencyType(habitDTO.getFrequencyType());
        habit.setFrequencyValue(habitDTO.getFrequencyValue());
        habit.setTags(habitDTO.getTags());
        habit.setDescription(habitDTO.getDescription());
        habit.setIcon(habitDTO.getIcon());

        // 处理时间转换（如果前端传了的话）
        if(habitDTO.getTimeStart() != null && !habitDTO.getTimeStart().isEmpty()){
            habit.setTimeStart(java.time.LocalTime.parse(habitDTO.getTimeStart()));
        }
        if(habitDTO.getTimeEnd() != null && !habitDTO.getTimeEnd().isEmpty()){
            habit.setTimeEnd(java.time.LocalTime.parse(habitDTO.getTimeEnd()));
        }
        // 2. 在把数据存进数据库之前，先校验逻辑
        if (habit.getFrequencyType() == 2 || habit.getFrequencyType() == 3) {
            if (habit.getFrequencyValue() == null || habit.getFrequencyValue().trim().isEmpty()) {
                return Result.error("您选择了每周或每月模式，请至少选择一天！");
            }
        }

        // 3. 保存进数据库
        boolean success = habitService.save(habit);

        if (success) {
            return Result.success("习惯创建成功！");
        }
        return Result.error("创建失败，请检查数据");
    }

    //显示习惯列表
    @GetMapping("/todayList")
    public Result<?> getTodayList(@RequestParam Long userId) {
        // 1. 查出该用户的所有习惯
        LambdaQueryWrapper<Habit> habitWrapper = new LambdaQueryWrapper<>();
        habitWrapper.eq(Habit::getUserId, userId).orderByAsc(Habit::getSortOrder);
        List<Habit> habitList = habitService.list(habitWrapper);

        // 2. 获取今天的日期和星期几
        LocalDate today = LocalDate.now();
        int dayOfWeek = today.getDayOfWeek().getValue(); // 获取今天是周几(1=周一, 7=周日)
        int dayOfMonth = today.getDayOfMonth();          // 获取今天是几号

        // 3. 过滤出【今天真正需要打卡】的习惯
        List<Habit> todayNeedHabits = habitList.stream().filter(habit -> {
            // 类型1：每天
            if (habit.getFrequencyType() == 1) {
                return true;
            }
            // 类型2：每周固定 (看 frequencyValue 里有没有包含今天的周几)
            if (habit.getFrequencyType() == 2 && habit.getFrequencyValue() != null) {
                return java.util.Arrays.asList(habit.getFrequencyValue().split(",")).contains(String.valueOf(dayOfWeek));
            }
            // 类型3：每月固定 (看 frequencyValue 里有没有包含今天的几号)
            if (habit.getFrequencyType() == 3 && habit.getFrequencyValue() != null) {
                return java.util.Arrays.asList(habit.getFrequencyValue().split(",")).contains(String.valueOf(dayOfMonth));
            }
            return false;
        }).collect(Collectors.toList());

        // 4. 把过滤后的 todayNeedHabits 组装成 HabitVO
        List<HabitVO> voList = todayNeedHabits.stream().map(habit -> {
            HabitVO vo = new HabitVO();
            vo.setId(habit.getId());
            vo.setName(habit.getName());
            vo.setIcon(habit.getIcon());
            vo.setTargetCount(habit.getTargetCount());
            vo.setTags(habit.getTags());
            vo.setFrequencyType(habit.getFrequencyType());
            vo.setTimeStart(habit.getTimeStart());
            vo.setTimeEnd(habit.getTimeEnd());

            // 查今天打卡次数
            LambdaQueryWrapper<CheckInRecord> recordWrapper = new LambdaQueryWrapper<>();
            recordWrapper.eq(CheckInRecord::getBizId, habit.getId())
                    .eq(CheckInRecord::getBizType, 1) // ⭐ 只统计习惯打卡
                    .eq(CheckInRecord::getCheckDate, today);
            long  count = checkInRecordService.count(recordWrapper);
            vo.setTodayCount((int) count);
            return vo;
        }).collect(java.util.stream.Collectors.toList());

        return Result.success(voList);
    }
    // 获取单个习惯详情（用于编辑回显）
    @GetMapping("{id}")
    public Result<?> getHabitDetail(@PathVariable Long id) {
        // 直接调用 MyBatis-Plus 自带的方法，它会自动过滤已逻辑删除的数据
        Habit habit = habitService.getById(id);

        if (habit == null) {
            return Result.error("习惯不存在或已被删除");
        }

        return Result.success(habit);
    }
    // 修改习惯接口
    @PutMapping
    public Result<?> updateHabit(@RequestBody HabitDTO habitDTO) {
        // 1.先校验id不能为空
        if (habitDTO.getId() == null) {
            return Result.error("习惯id不能为空！");
        }
        // 2. 查库
        Habit habit = habitService.getById(habitDTO.getId());
        if (habit == null) {
            return Result.error("习惯不存在");
        }

        // 3. 更新基础字段
        habit.setName(habitDTO.getName());
        habit.setIcon(habitDTO.getIcon());
        habit.setTargetCount(habitDTO.getTargetCount());
        habit.setTags(habitDTO.getTags());
        habit.setDescription(habitDTO.getDescription());
        habit.setFrequencyType(habitDTO.getFrequencyType());
        habit.setFrequencyValue(habitDTO.getFrequencyValue());

        // ⭐ 4. 处理时间转换（绝不漏掉！）
        if (habitDTO.getTimeStart() != null && !habitDTO.getTimeStart().isEmpty()) {
            habit.setTimeStart(java.time.LocalTime.parse(habitDTO.getTimeStart()));
        } else {
            // 如果前端传了空字符串，说明用户清空了时间，数据库也应该清空
            habit.setTimeStart(null);
        }

        if (habitDTO.getTimeEnd() != null && !habitDTO.getTimeEnd().isEmpty()) {
            habit.setTimeEnd(java.time.LocalTime.parse(habitDTO.getTimeEnd()));
        } else {
            habit.setTimeEnd(null);
        }

        // 5. 保存修改
        boolean success = habitService.updateById(habit);
        if (success) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败，请稍后重试");
    }
    // 删除习惯接口
    @DeleteMapping("{id}")
    public Result<?> deleteHabit(@PathVariable Long id) {
        boolean success = habitService.removeById(id);
        if (success) {
            return Result.success("已删除该习惯");
        }
        return Result.error("删除失败，习惯可能不存在");
    }
}