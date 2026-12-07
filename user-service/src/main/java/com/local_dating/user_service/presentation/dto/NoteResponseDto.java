package com.local_dating.user_service.presentation.dto;

import java.time.Instant;

/** 메모 엔티티에서 외부에 공개할 필드만 선택한 응답 DTO. */
public record NoteResponseDto(Long id, String title, String content, Instant createdAt) {
}
