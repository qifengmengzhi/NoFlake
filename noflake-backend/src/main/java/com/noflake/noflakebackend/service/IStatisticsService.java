package com.noflake.noflakebackend.service;

public interface IStatisticsService {
    int calculateCurrentStreak(Long userId);
}