package com.sudip.devora.dto.auth;

public record SignupRequest(
        String email,
        String password,
        String name
) {
}
