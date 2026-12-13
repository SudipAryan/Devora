package com.sudip.devora.service;

import com.sudip.devora.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
