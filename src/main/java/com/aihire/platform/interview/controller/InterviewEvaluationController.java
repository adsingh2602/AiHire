package com.aihire.platform.interview.controller;

import com.aihire.platform.interview.dto.*;
import com.aihire.platform.interview.entity.InterviewResult;
import com.aihire.platform.interview.service.InterviewEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/interviews")
public class InterviewEvaluationController {

    private final InterviewEvaluationService service;

    @PostMapping("/{sessionId}/evaluate")
    public InterviewResultResponse evaluate(
            @PathVariable UUID sessionId,
            @RequestBody AnswerSubmissionRequest request) {

        InterviewResult result = service.evaluate(sessionId, request);

        return InterviewResultResponse.builder()
                .technicalScore(result.getTechnicalScore())
                .communicationScore(result.getCommunicationScore())
                .hireRecommendation(result.getHireRecommendation())
                .evaluationJson(result.getEvaluationJson())
                .build();
    }
}
