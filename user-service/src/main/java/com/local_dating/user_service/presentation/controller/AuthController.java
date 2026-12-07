package com.local_dating.user_service.presentation.controller;

import com.local_dating.user_service.application.AuthService;
import com.local_dating.user_service.presentation.dto.LoginRequestDto;
import com.local_dating.user_service.presentation.dto.TokenResponseDto;
import jakarta.validation.Valid;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/** 자체 인증 모드의 로그인 API. 실제 인증과 발급은 AuthService에 위임한다. */
@RestController
@RequestMapping("/api/v1/auth")
@ConditionalOnProperty(name = "app.auth.mode", havingValue = "self")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDto> login(@Valid @RequestBody LoginRequestDto request) {
        // HTTP 응답과 인증 실패의 HTTP 상태 변환만 담당한다.
        try {
            return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                    .body(authService.login(request));
        } catch (AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
    }

}
