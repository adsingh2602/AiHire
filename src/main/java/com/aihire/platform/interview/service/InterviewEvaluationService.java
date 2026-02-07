package com.aihire.platform.interview.service;

import com.aihire.platform.interview.entity.InterviewResult;
import com.aihire.platform.interview.repository.InterviewResultRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InterviewEvaluationService {

    private final InterviewResultRepository repository;
    private final ObjectMapper mapper;

    public InterviewResult evaluate(UUID sessionId, Object answers) {

        // 👉 Replace this block with your Groq / OpenAI call
        Map<String,Object> fakeAiResponse = Map.of(
                "technical_score", 8,
                "communication_score", 7,
                "hire_recommendation", "YES",
                "summary", "Strong fundamentals, good clarity"
        );

        try {
            InterviewResult result = InterviewResult.builder()
                    .sessionId(sessionId)
                    .answersJson(mapper.writeValueAsString(answers))
                    .evaluationJson(mapper.writeValueAsString(fakeAiResponse))
                    .technicalScore(8.0)
                    .communicationScore(7.0)
                    .hireRecommendation("YES")
                    .createdAt(Instant.now())
                    .build();

            return repository.save(result);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
