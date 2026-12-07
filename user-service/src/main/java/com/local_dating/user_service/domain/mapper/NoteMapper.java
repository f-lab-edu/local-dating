package com.local_dating.user_service.domain.mapper;

import com.local_dating.user_service.config.MapStructConfig;
import com.local_dating.user_service.domain.entity.Note;
import com.local_dating.user_service.presentation.dto.NoteResponseDto;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.mapstruct.Mapper;

/** 메모 엔티티의 응답 DTO 변환을 담당한다. 구현체는 MapStruct가 컴파일 시 생성한다. */
@Mapper(config = MapStructConfig.class)
public interface NoteMapper {
    NoteResponseDto toResponse(Note note);

    // DB에 저장한 UTC 시각을 응답용 Instant로 변환한다.
    default Instant toInstant(LocalDateTime value) {
        return value == null ? null : value.toInstant(ZoneOffset.UTC);
    }
}
