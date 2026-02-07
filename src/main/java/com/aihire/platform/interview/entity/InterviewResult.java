package com.aihire.platform.interview.entity;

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
public class InterviewResult {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID sessionId;

    @Column(columnDefinition = "TEXT")
    private String answersJson;

    @Column(columnDefinition = "TEXT")
    private String evaluationJson;

    private Double technicalScore;
    private Double communicationScore;

    private String hireRecommendation;

    private Instant createdAt;
}
