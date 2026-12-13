package com.sudip.devora.dto.member;

import com.sudip.devora.enums.ProjectRole;

public record UpdateMemberRoleRequest(
        ProjectRole role
) {
}
