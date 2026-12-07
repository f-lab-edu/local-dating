package com.local_dating.user_service.presentation.dto;

/** 발급된 Access Token과 만료까지의 초 단위 시간을 전달한다. 토큰은 로그에 노출하지 않는다. */
public record TokenResponseDto(String accessToken, String tokenType, long expiresIn) {
    @Override public String toString() { return "TokenResponseDto[REDACTED]"; }
}
