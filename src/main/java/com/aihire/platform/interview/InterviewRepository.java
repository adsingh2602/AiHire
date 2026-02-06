package com.aihire.platform.interview;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InterviewRepository
        extends JpaRepository<InterviewSessionEntity, UUID> {
}
