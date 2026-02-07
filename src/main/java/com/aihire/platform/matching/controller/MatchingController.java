package com.aihire.platform.matching.controller;

import com.aihire.platform.matching.dto.MatchResponse;
import com.aihire.platform.matching.entity.JobMatch;
import com.aihire.platform.matching.service.MatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/matching")
public class MatchingController {

    private final MatchingService service;

    @PostMapping("/{resumeId}/{jobId}")
    public MatchResponse match(
            @PathVariable UUID resumeId,
            @PathVariable UUID jobId) {

        JobMatch match = service.match(resumeId, jobId);

        return MatchResponse.builder()
                .matchScore(match.getMatchScore())
                .matchJson(match.getMatchJson())
                .build();
    }
}
