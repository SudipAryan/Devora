package com.sudip.devora.service;

import com.sudip.devora.dto.subscription.CheckResponse;
import com.sudip.devora.dto.subscription.CheckoutRequest;
import com.sudip.devora.dto.subscription.PortalResponse;
import com.sudip.devora.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
