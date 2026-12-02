package com.noflake.noflakebackend.service.impl;

import com.noflake.noflakebackend.entity.Habit;
import com.noflake.noflakebackend.mapper.HabitMapper;
import com.noflake.noflakebackend.service.IHabitService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 日常习惯表 服务实现类
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Service
public class HabitServiceImpl extends ServiceImpl<HabitMapper, Habit> implements IHabitService {

}
