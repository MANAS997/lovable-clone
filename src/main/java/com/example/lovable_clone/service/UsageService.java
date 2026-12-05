package com.example.lovable_clone.service;

import com.example.lovable_clone.dto.subscription.PlanLimitsResponse;
import com.example.lovable_clone.dto.subscription.UsageTodayResponse;

public interface UsageService {




    void recordTokenUsage(Long userId, int actualTokens);
    void checkDailyTokensUsage();
}
