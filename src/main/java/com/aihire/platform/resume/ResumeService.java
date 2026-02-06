package com.aihire.platform.resume;

import com.aihire.platform.ai.service.AiResumeParserService;
import com.aihire.platform.ai.service.ResumeTextExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.*;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final ResumeTextExtractor extractor;
    private final AiResumeParserService aiParser;

    public ResumeEntity uploadResume(MultipartFile file, Authentication authentication) {

        UUID userId = UUID.fromString(authentication.getName());

        try {
            Path dir = Paths.get("storage/resumes/" + userId);
            Files.createDirectories(dir);

            Path filePath = dir.resolve(file.getOriginalFilename());
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            ResumeEntity resume = ResumeEntity.builder()
                    .userId(userId)
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .filePath(filePath.toString())
                    .uploadedAt(Instant.now())
                    .build();

            return resumeRepository.save(resume);

        } catch (Exception e) {
            throw new RuntimeException("Resume upload failed", e);
        }
    }

    public String analyze(UUID id) {

        try {
            ResumeEntity resume = resumeRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Resume not found"));

            File file = new File(resume.getFilePath());

            if (!file.exists()) {
                throw new RuntimeException("Resume file not found on disk: " + file.getAbsolutePath());
            }

            String text = extractor.extractText(file);

            System.out.println("PDF text length = " + text.length());

            String aiJson = aiParser.analyze(text);

            resume.setParsedJson(aiJson);
            resumeRepository.save(resume);

            return aiJson;

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

}
