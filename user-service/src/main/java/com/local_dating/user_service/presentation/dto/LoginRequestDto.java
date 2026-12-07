package com.local_dating.user_service.presentation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** 자체 인증 모드의 로그인 입력. 비밀번호는 toString에 노출하지 않는다. */
public record LoginRequestDto(
        @Schema(description = "로그인 계정명. 예제 값은 기본 local 프로필 전용이다.", example = "developer")
        @NotBlank @Size(max = 100) String username,
        @Schema(description = "로그인 비밀번호. 예제 값은 기본 local 프로필 전용이다.", example = "local-change-me")
        @NotBlank @Size(max = 72) String password) {
    @Override public String toString() { return "LoginRequestDto[REDACTED]"; }
}
