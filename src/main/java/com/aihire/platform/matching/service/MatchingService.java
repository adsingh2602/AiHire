package com.aihire.platform.matching.service;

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

    public JobMatch match(UUID resumeId, UUID jobId) {

        // 👉 Replace with AI call
        Map<String,Object> fake = Map.of(
                "match_score", 82,
                "missing_skills", new String[]{"Docker"},
                "fit_summary", "Good backend fit"
        );

        try {
            JobMatch match = JobMatch.builder()
                    .resumeId(resumeId)
                    .jobId(jobId)
                    .matchScore(82.0)
                    .matchJson(mapper.writeValueAsString(fake))
                    .createdAt(Instant.now())
                    .build();

            return repository.save(match);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
