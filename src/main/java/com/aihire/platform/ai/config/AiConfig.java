package com.aihire.platform.ai.config;

import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public OpenAiChatClient openAiChatClient() {

        OpenAiApi api = new OpenAiApi(System.getenv("OPENAI_API_KEY"));

        return new OpenAiChatClient(api);
    }
}