package com.aihire.platform.matching.service;

import com.aihire.platform.ai.GroqClient;
import com.aihire.platform.matching.entity.JobMatch;
import com.aihire.platform.matching.repository.JobMatchRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MatchingService {

    private final JobMatchRepository repository;
    private final ObjectMapper mapper;
    private final GroqClient groqClient;

    public JobMatch match(UUID resumeId, UUID jobId) {

        try {

            String prompt = """
You are a recruiter AI.

Return ONLY JSON:

{
 "match_score": number,
 "missing_skills": [],
 "fit_summary": ""
}

Resume ID: %s
Job ID: %s
""".formatted(resumeId, jobId);

            String aiResponse = groqClient.chat(prompt);

            Map<String,Object> parsed =
                    mapper.readValue(aiResponse, Map.class);

            JobMatch match = JobMatch.builder()
                    .resumeId(resumeId)
                    .jobId(jobId)
                    .matchScore(
                            Double.valueOf(parsed.get("match_score").toString()))
                    .matchJson(aiResponse)
                    .createdAt(Instant.now())
                    .build();

            return repository.save(match);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
