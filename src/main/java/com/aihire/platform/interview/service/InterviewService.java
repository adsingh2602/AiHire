package com.aihire.platform.interview.service;

import com.aihire.platform.ai.service.AiInterviewService;
import com.aihire.platform.interview.entity.InterviewSessionEntity;
import com.aihire.platform.interview.repository.InterviewRepository;
import com.aihire.platform.job.JobEntity;
import com.aihire.platform.job.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InterviewService {

    private final JobRepository jobRepo;
    private final InterviewRepository repo;
    private final AiInterviewService ai;

    public InterviewSessionEntity generate(UUID jobId, Authentication auth) {

        JobEntity job = jobRepo.findById(jobId)
                .orElseThrow();

        String questions = ai.generate(
                job.getTitle(),
                job.getRequiredSkills(),
                job.getMinExperience()
        );

        InterviewSessionEntity s = InterviewSessionEntity.builder()
                .jobId(jobId)
                .candidateId(UUID.fromString(auth.getName()))
                .questionsJson(questions)
                .createdAt(Instant.now())
                .status("CREATED")
                .build();

        return repo.save(s);
    }
}
