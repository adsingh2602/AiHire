package com.aihire.platform.interview.service;

import com.aihire.platform.ai.GroqClient;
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
    private final GroqClient groqClient;

    public InterviewResult evaluate(UUID sessionId, Object answers) {

        try {

            String answersJson = mapper.writeValueAsString(answers);

            String prompt = """
You are an expert technical interviewer.

Evaluate candidate answers and return ONLY JSON:

{
 "technical_score": number,
 "communication_score": number,
 "strengths": [],
 "weaknesses": [],
 "improvements": [],
 "hire_recommendation": "YES or NO"
}

Answers:
""" + answersJson;

            String aiResponse = groqClient.chat(prompt);

            Map<String,Object> parsed =
                    mapper.readValue(aiResponse, Map.class);

            InterviewResult result = InterviewResult.builder()
                    .sessionId(sessionId)
                    .answersJson(answersJson)
                    .evaluationJson(aiResponse)
                    .technicalScore(
                            Double.valueOf(parsed.get("technical_score").toString()))
                    .communicationScore(
                            Double.valueOf(parsed.get("communication_score").toString()))
                    .hireRecommendation(
                            parsed.get("hire_recommendation").toString())
                    .createdAt(Instant.now())
                    .build();

            return repository.save(result);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
