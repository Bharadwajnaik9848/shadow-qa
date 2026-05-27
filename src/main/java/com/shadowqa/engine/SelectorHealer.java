package com.shadowqa.engine;

import com.microsoft.playwright.Page;
import com.shadowqa.config.AIConfig;
import dev.langchain4j.model.chat.ChatModel;

public class SelectorHealer {
    private final ChatModel model;

    public SelectorHealer() {
        this.model = AIConfig.getModel();
    }

    public String healBrokenSelector(Page page, String brokenSelector, String objective) {
        System.out.println("[HEALER] Analyzing broken state for: " + brokenSelector);

        String fullDOM = (String) page.evaluate("() => document.body.innerHTML");
        String adaptiveDOM = fullDOM.substring(0, Math.min(fullDOM.length(), 20000));

        String structuralRepairPrompt = String.format("""
            You are the Self-Healing module for Shadow-QA.
            An automated browser action failed because this selector was missing: '%s'.
            The desired goal was to: %s.

            Analyze the current page HTML code below and identify the updated, correct CSS selector or ID path that achieves the intent.

            HTML Page Source:
            \"\"\"
            %s
            \"\"\"

            CRITICAL: Return ONLY the raw valid CSS selector string. Do not include markdown formats, explanation text, or backticks.
            """, brokenSelector, objective, adaptiveDOM);

        String dynamicFix = model.chat(structuralRepairPrompt).trim();
        System.out.println("[HEALER] Dynamic patch computed: '" + dynamicFix + "'");
        return dynamicFix;
    }
}