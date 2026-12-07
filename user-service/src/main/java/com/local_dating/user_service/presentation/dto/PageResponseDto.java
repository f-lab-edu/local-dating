package com.local_dating.user_service.presentation.dto;

import java.util.List;
import org.springframework.data.domain.Page;

/** Spring Data Page를 API 공통 목록 응답으로 변환한다. page는 0부터 시작한다. */
public record PageResponseDto<T>(List<T> content, int page, int size, long totalElements, int totalPages) {

    public static <T> PageResponseDto<T> from(Page<T> page) {
        return new PageResponseDto<>(page.getContent(), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
