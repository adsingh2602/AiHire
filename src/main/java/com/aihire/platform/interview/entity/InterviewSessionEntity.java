package com.aihire.platform.interview.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "interview_sessions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewSessionEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID jobId;

    private UUID candidateId;

    @Column(columnDefinition = "TEXT")
    private String questionsJson;

    private Instant createdAt;

    private String status;
}
