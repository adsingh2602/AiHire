package com.aihire.platform.matching.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobMatch {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID resumeId;
    private UUID jobId;

    private Double matchScore;

    @Column(columnDefinition = "TEXT")
    private String matchJson;

    private Instant createdAt;
}
