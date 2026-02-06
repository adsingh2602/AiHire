package com.aihire.platform.ai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiResumeParserService {

    private final OpenAiChatClient chatClient;

    private static final String PROMPT = """
You are an expert technical recruiter.

Return ONLY valid JSON:

{
  "skills": [],
  "primary_role": "",
  "years_experience": 0,
  "education": "",
  "strengths": [],
  "skill_gaps": [],
  "seniority_level": "",
  "confidence_score": 0
}

Resume:
%s
""";

    public String analyze(String text) {

        if (text == null || text.isBlank()) {
            throw new RuntimeException("Resume text is empty");
        }

        if (text.length() > 10000) {
            text = text.substring(0, 10000);
        }

        String prompt = PROMPT.formatted(text);

        return chatClient.call(prompt);
    }
}