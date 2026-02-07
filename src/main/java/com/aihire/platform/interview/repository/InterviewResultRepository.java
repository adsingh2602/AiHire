package com.aihire.platform.interview.repository;

import com.aihire.platform.interview.entity.InterviewResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InterviewResultRepository extends JpaRepository<InterviewResult, UUID> {
}
