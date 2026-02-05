package com.aihire.platform.resume;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeRepository resumeRepository;

    @Operation(
            summary = "Upload resume (CANDIDATE only)",
            description = "Upload resume file (PDF/DOC)"
    )
    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<?> uploadResume(
            @RequestPart("file") MultipartFile file,
            Authentication authentication
    ) {
        ResumeEntity saved = resumeService.uploadResume(file, authentication);
        return ResponseEntity.ok(saved.getId()); //  return resumeId
    }

    @PostMapping("/{id}/analyze")
    public ResponseEntity<?> analyze(@PathVariable UUID id) {
        return ResponseEntity.ok(resumeService.analyze(id));
    }

    @GetMapping
    public List<ResumeEntity> list() {
        return resumeRepository.findAll();
    }
}
