package com.aihire.platform.resume;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "resumes")
@Getter @Setter
@NoArgsConstructor
public class ResumeEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;
    private String fileName;
    private String fileType;
    private String filePath;
    private Instant uploadedAt;
}
