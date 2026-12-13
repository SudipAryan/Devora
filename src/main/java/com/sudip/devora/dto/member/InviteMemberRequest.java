package com.sudip.devora.dto.member;

import com.sudip.devora.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
