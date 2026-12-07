package com.local_dating.user_service.presentation.dto;

/** 공개 서비스 식별 정보와 상태 확인 경로를 전달한다. */
public record ApplicationInfoDto(String application, String health) {
}
