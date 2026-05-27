package com.shadowqa;

import com.shadowqa.agent.QAAgent;
import com.shadowqa.config.AIConfig;
import com.shadowqa.tools.WebAutomationTools;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;

public class ShadowQAEngine {

    public static void main(String[] args) {
        System.out.println("[SHADOW-QA] Starting Agentic Testing Infrastructure...");

        WebAutomationTools toolBox = new WebAutomationTools();

        QAAgent autonomousTester = AiServices.builder(QAAgent.class)
                .chatModel(AIConfig.getModel())          // FIXED: chatLanguageModel() → chatModel()
                .chatMemory(MessageWindowChatMemory.withMaxMessages(15))
                .tools(toolBox)
                .build();

        String multiStepScenario = """
                Go to the website 'https://example.com'.
                Locate the primary header element on that page,
                extract its content, and let me know if it states 'Example Domain'.
                """;

        System.out.println("[SHADOW-QA] Dispatching execution scenario to Agent...");
        String outputLog = autonomousTester.executeTestCase(multiStepScenario);

        System.out.println("\n================= SYSTEM RUN COMPLETED =================");
        System.out.println(outputLog);
        System.out.println("========================================================");
    }
}