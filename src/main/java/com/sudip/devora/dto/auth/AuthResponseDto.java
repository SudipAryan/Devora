package com.sudip.devora.dto.auth;

public record AuthResponseDto(
        String token,
        UserProfileResponse user
) {
}
