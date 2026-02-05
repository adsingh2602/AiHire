package com.aihire.platform.resume;

import com.aihire.platform.resume.ResumeEntity;
import com.aihire.platform.resume.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;

    public void uploadResume(MultipartFile file, Authentication authentication) {

        UUID userId = UUID.fromString(authentication.getName());

        try {
            Path dir = Paths.get("storage/resumes/" + userId);
            Files.createDirectories(dir);

            Path filePath = dir.resolve(file.getOriginalFilename());
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            ResumeEntity resume = new ResumeEntity();
            resume.setUserId(userId);
            resume.setFileName(file.getOriginalFilename());
            resume.setFileType(file.getContentType());
            resume.setFilePath(filePath.toString());
            resume.setUploadedAt(Instant.now());

            resumeRepository.save(resume);

        } catch (Exception e) {
            throw new RuntimeException("Resume upload failed", e);
        }
    }
}
