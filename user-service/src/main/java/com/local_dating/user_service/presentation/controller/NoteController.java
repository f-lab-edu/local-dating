package com.local_dating.user_service.presentation.controller;

import com.local_dating.user_service.presentation.dto.PageResponseDto;
import com.local_dating.user_service.presentation.dto.NoteRequestDto;
import com.local_dating.user_service.presentation.dto.NoteResponseDto;
import com.local_dating.user_service.application.NoteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/** 인증된 사용자가 메모 CRUD를 호출하는 예제 REST API. */
@RestController
@RequestMapping("/api/v1/notes")
@io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "bearerAuth")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_notes.read')")
    public PageResponseDto<NoteResponseDto> findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
        return PageResponseDto.from(service.findAll(page, size));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_notes.read')")
    public NoteResponseDto findById(@PathVariable @Positive long id) {
        return service.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') and hasAuthority('SCOPE_notes.write')")
    public ResponseEntity<NoteResponseDto> create(@Valid @RequestBody NoteRequestDto request) {
        NoteResponseDto note = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(note.id()).toUri();
        return ResponseEntity.created(location).body(note);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') and hasAuthority('SCOPE_notes.write')")
    public NoteResponseDto update(@PathVariable @Positive long id, @Valid @RequestBody NoteRequestDto request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER') and hasAuthority('SCOPE_notes.write')")
    public ResponseEntity<Void> delete(@PathVariable @Positive long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
