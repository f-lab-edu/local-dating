package com.local_dating.user_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/** 예제 메모가 존재하지 않을 때 발생하는 404 매핑 예외. */
public class NoteNotFoundException extends ResponseStatusException {

    public NoteNotFoundException(long id) {
        super(HttpStatus.NOT_FOUND, "Note " + id + " was not found.");
    }
}
