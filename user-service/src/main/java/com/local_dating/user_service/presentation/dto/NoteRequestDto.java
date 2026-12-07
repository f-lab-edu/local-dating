package com.local_dating.user_service.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** 메모 생성·전체 수정에 필요한 입력 및 API 수준 검증 규칙. */
public record NoteRequestDto(@NotBlank @Size(max = 100) String title, @NotBlank @Size(max = 2000) String content) {
}
