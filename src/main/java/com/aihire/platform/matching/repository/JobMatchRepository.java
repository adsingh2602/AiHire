package com.aihire.platform.matching.repository;

import com.aihire.platform.matching.entity.JobMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface JobMatchRepository extends JpaRepository<JobMatch, UUID> {
}
