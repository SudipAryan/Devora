package com.sudip.devora.service;

import com.sudip.devora.dto.auth.AuthResponseDto;
import com.sudip.devora.dto.auth.LoginRequest;
import com.sudip.devora.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponseDto signUp(SignupRequest request);

    AuthResponseDto login(LoginRequest request);
}
