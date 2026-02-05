package com.aihire.platform.resume;

import com.aihire.platform.resume.ResumeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ResumeRepository extends JpaRepository<ResumeEntity, UUID> {
}
