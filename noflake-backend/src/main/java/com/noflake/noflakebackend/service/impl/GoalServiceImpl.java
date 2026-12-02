package com.noflake.noflakebackend.service.impl;

import com.noflake.noflakebackend.entity.Goal;
import com.noflake.noflakebackend.mapper.GoalMapper;
import com.noflake.noflakebackend.service.IGoalService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 阶段目标表 服务实现类
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Service
public class GoalServiceImpl extends ServiceImpl<GoalMapper, Goal> implements IGoalService {

}
