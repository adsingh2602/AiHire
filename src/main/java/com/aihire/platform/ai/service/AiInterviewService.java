package com.aihire.platform.ai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiInterviewService {

    private final ChatClient chatClient;

    private static final String PROMPT = """
Generate 5 technical interview questions in JSON.

Return ONLY JSON:

{
 "questions":[
   {"id":1,"question":"..."}
 ]
}

Job Title: %s
Skills: %s
Experience: %d years
""";

    public String generate(String title, String skills, int exp) {
        String prompt = PROMPT.formatted(title, skills, exp);
        return chatClient.call(prompt);
    }
}
