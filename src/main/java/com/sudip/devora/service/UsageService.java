package com.sudip.devora.service;

import com.sudip.devora.dto.subscription.UsageTodayResponse;
import com.sudip.devora.dto.subscription.planLimitResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    planLimitResponse getCurrentSubscriptionLimitOfUser(Long userId);
}