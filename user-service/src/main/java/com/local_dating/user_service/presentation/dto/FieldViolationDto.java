package com.local_dating.user_service.presentation.dto;

/** 입력 검증 실패 시 필드명과 오류 메시지를 반환하는 DTO. */
public record FieldViolationDto(String field, String message) {
}
