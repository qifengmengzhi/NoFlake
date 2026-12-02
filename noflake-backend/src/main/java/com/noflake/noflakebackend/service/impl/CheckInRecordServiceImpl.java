package com.noflake.noflakebackend.service.impl;

import com.noflake.noflakebackend.entity.CheckInRecord;
import com.noflake.noflakebackend.mapper.CheckInRecordMapper;
import com.noflake.noflakebackend.service.ICheckInRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 全局打卡流水表 服务实现类
 * </p>
 *
 * @author qimengdan
 * @since 2026-12-01
 */
@Service
public class CheckInRecordServiceImpl extends ServiceImpl<CheckInRecordMapper, CheckInRecord> implements ICheckInRecordService {

}
