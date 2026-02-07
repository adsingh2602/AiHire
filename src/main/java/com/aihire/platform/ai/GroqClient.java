package com.aihire.platform.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class GroqClient {

    @Value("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")
    private String apiKey;

    private final ObjectMapper mapper;
    private final RestTemplate restTemplate = new RestTemplate();

    private static final String URL = "https://api.groq.com/openai/v1/chat/completions";

    public String chat(String prompt) {

        Map<String,Object> body = Map.of(
                "model", "llama-3.1-8b-instant",
                "messages", List.of(
                        Map.of("role","user","content",prompt)
                ),
                "temperature", 0.2
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<?> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(URL, entity, String.class);

        try {
            JsonNode root = mapper.readTree(response.getBody());
            return root.get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
