package com.sudip.devora.contoller;

import com.sudip.devora.dto.auth.AuthResponseDto;
import com.sudip.devora.dto.auth.LoginRequest;
import com.sudip.devora.dto.auth.SignupRequest;
import com.sudip.devora.dto.auth.UserProfileResponse;
import com.sudip.devora.service.AuthService;
import com.sudip.devora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;


    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDto> signUp(SignupRequest request) {
        return ResponseEntity.ok(authService.signUp(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile() {
        Long userId = 1L; // Replace with actual user ID retrieval logic
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}
