package com.aihire.platform.job;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService service;

    @PostMapping
    @PreAuthorize("hasRole('RECRUITER')")
    public JobEntity create(@RequestBody JobEntity job, Authentication auth) {
        return service.create(job, auth);
    }

    @GetMapping
    public List<JobEntity> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public JobEntity get(@PathVariable UUID id) {
        return service.get(id);
    }
}
