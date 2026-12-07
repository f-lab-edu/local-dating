package com.local_dating.user_service.infrastructure.repository;

import com.local_dating.user_service.domain.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

/** 이 서비스가 소유하는 메모 테이블의 기본 CRUD를 제공한다. */
public interface NoteRepository extends JpaRepository<Note, Long> {
}
