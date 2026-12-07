package com.local_dating.user_service.application;

import com.local_dating.user_service.domain.entity.Note;
import com.local_dating.user_service.domain.mapper.NoteMapper;
import com.local_dating.user_service.presentation.dto.NoteRequestDto;
import com.local_dating.user_service.presentation.dto.NoteResponseDto;
import com.local_dating.user_service.infrastructure.repository.NoteRepository;
import com.local_dating.user_service.exception.NoteNotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 메모 CRUD의 유스케이스와 트랜잭션 범위를 관리한다.
 * Repository로 엔티티를 조회하고 Mapper로 DTO를 반환한다.
 * 조회는 읽기 전용이며 쓰기는 메서드별 트랜잭션으로 전환한다.
 */
@Service
@Transactional(readOnly = true)
public class NoteService {

    private final NoteRepository repository;
    private final NoteMapper mapper;

    public NoteService(NoteRepository repository, NoteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<NoteResponseDto> findAll(int page, int size) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return repository.findAll(pageable).map(mapper::toResponse);
    }

    public NoteResponseDto findById(long id) {
        return mapper.toResponse(getNote(id));
    }

    @Transactional
    public NoteResponseDto create(NoteRequestDto request) {
        // 엔티티 생성은 매퍼가 아닌 도메인 생성자에 맡긴다.
        return mapper.toResponse(repository.save(new Note(request.title(), request.content())));
    }

    @Transactional
    public NoteResponseDto update(long id, NoteRequestDto request) {
        Note note = getNote(id);
        // 트랜잭션 종료 시 JPA 변경 감지로 UPDATE가 실행된다.
        note.update(request.title(), request.content());
        return mapper.toResponse(note);
    }

    @Transactional
    public void delete(long id) {
        repository.delete(getNote(id));
    }

    private Note getNote(long id) {
        return repository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
    }
}
