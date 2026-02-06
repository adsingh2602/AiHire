package com.aihire.platform.job;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository repo;

    public JobEntity create(JobEntity job, Authentication auth) {
        job.setCreatedBy(UUID.fromString(auth.getName()));
        job.setCreatedAt(Instant.now());
        return repo.save(job);
    }

    public List<JobEntity> list() {
        return repo.findAll();
    }

    public JobEntity get(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }
}
