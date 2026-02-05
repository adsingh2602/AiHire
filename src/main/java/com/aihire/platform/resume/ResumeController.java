package com.aihire.platform.resume;

import com.aihire.platform.resume.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @Operation(
            summary = "Upload resume (CANDIDATE only)",
            description = "Upload resume file (PDF/DOC)"
    )
    @PostMapping(
            value = "/upload",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<String> uploadResume(
            @RequestPart("file") MultipartFile file,
            Authentication authentication
    ) {
        resumeService.uploadResume(file, authentication);
        return ResponseEntity.ok("Resume uploaded successfully");
    }
}
