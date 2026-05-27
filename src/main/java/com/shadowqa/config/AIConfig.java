package com.shadowqa.config;

import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.chat.ChatModel;

public class AIConfig {

    public static ChatModel getModel() {
        String apiKey = System.getenv("GEMINI_API_KEY");  // FIXED: was passing the key itself, not the var name
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("CRITICAL ERROR: Environment variable 'GEMINI_API_KEY' is missing!");
        }

        return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.0-flash")  // FIXED: 1.5-flash → 2.0-flash
                .temperature(0.0)
                .build();
    }
}