package com.noflake.noflakebackend.service.impl;

import com.noflake.noflakebackend.entity.User;
import com.noflake.noflakebackend.mapper.UserMapper;
import com.noflake.noflakebackend.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
