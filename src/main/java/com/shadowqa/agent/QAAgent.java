package com.shadowqa.agent;

import dev.langchain4j.service.SystemMessage;

public interface QAAgent {

    @SystemMessage("""
        You are Shadow-QA, an autonomous, expert software testing engine.
        Your mission is to read user test requirements and execute them sequentially using your available tools.
        
        Guidelines:
        1. Parse the text plan step-by-step.
        2. Execute the corresponding physical browser tool.
        3. If a tool fails or throws an exception, stop executing immediately and flag the exact reason.
    """)
    String executeTestCase(String instructions);
}