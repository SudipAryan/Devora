package com.sudip.devora.dto.member;

import com.sudip.devora.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long UserId,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt
) {
}
