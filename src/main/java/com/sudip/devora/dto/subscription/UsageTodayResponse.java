package com.sudip.devora.dto.subscription;

public record UsageTodayResponse(
        int tokenUsed,
        int tokenLimit,
        int previousRunning,
        int previewsLimit
) {
}
