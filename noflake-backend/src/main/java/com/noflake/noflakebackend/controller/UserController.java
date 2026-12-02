package com.noflake.noflakebackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.noflake.noflakebackend.dto.DailyRewardDTO;
import com.noflake.noflakebackend.entity.User;
import com.noflake.noflakebackend.service.IUserService;
import com.noflake.noflakebackend.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private IUserService userService;

    // 1. 用户注册接口
    @PostMapping("/register")
    public Result<?> register(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();

        // 检查用户名是否已存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        if (userService.getOne(wrapper) != null) {
            // 直接返回错误结果
            return Result.error("用户名已存在！");
        }

        // 保存用户
        userService.save(user);
        // 直接返回成功结果
        return Result.success("注册成功，去登录吧！", null);
    }

    // 2. 用户登录接口
    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();

        // 根据用户名和密码去数据库查
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername())
                .eq(User::getPassword, user.getPassword());
        User loginUser = userService.getOne(wrapper);

        if (loginUser != null) {
            // 登录成功，直接返回 Result 对象，自带 code 200
            return Result.success("登录成功！", loginUser);
        } else {
            // 登录失败，返回错误提示
            return Result.error("账号或密码错误！");
        }
    }
    // 3. 用户设置日常奖励（局部更新）
    @PostMapping("/updateDailyReward")
    public Result<?> updateDailyReward(@RequestBody DailyRewardDTO dto) {
        // 使用 UpdateWrapper 只更新指定的字段
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(User::getId, dto.getUserId())
                .set(User::getDailyReward, dto.getDailyReward());

        // 直接执行更新
        boolean success = userService.update(updateWrapper);

        if (success) {
            return Result.success("日常奖励修改成功");
        }
        return Result.error("用户不存在或修改失败");
    }
}