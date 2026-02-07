package com.aihire.platform.interview.repository;

import com.aihire.platform.interview.entity.InterviewSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InterviewRepository
        extends JpaRepository<InterviewSessionEntity, UUID> {
}
