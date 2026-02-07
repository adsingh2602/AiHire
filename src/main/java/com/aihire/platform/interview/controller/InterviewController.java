package com.aihire.platform.interview.controller;

import com.aihire.platform.interview.entity.InterviewSessionEntity;
import com.aihire.platform.interview.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService service;

    @PostMapping("/generate/{jobId}")
    public InterviewSessionEntity generate(
            @PathVariable UUID jobId,
            Authentication auth) {

        return service.generate(jobId, auth);
    }
}
