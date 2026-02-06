package com.aihire.platform.job;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 1000)
    private String requiredSkills;

    private Integer minExperience;

    private UUID createdBy;

    private Instant createdAt;
}
