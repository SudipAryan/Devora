package com.sudip.devora.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
