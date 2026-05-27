package com.shadowqa.tools;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.shadowqa.engine.SelectorHealer;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

public class WebAutomationTools {
    private final Page page;
    private final SelectorHealer healer;

    public WebAutomationTools() {
        // Initializing the browser. SetHeadless(false) lets you physically watch the browser run.
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        this.page = browser.newPage();
        this.healer = new SelectorHealer();
    }

    @Tool("Navigates the web browser to a specified website URL")
    public void navigateTo(@P("The full web URL including http/https") String url) {
        System.out.println("[TOOL] Action: Navigating to -> " + url);
        page.navigate(url);
    }

    @Tool("Clicks a specific item on the page using its CSS selector")
    public void clickElement(@P("The target elements CSS selector or ID path") String selector) {
        try {
            System.out.println("[TOOL] Action: Attempting click on -> " + selector);
            page.click(selector);
        } catch (Exception e) {
            System.out.println("[TOOL] Warning: Element failed! Initiating self-healing protocol...");
            // Route the broken selector to the healer engine to calculate a fix on the fly
            String fixedSelector = healer.healBrokenSelector(page, selector, "Click the element");
            page.click(fixedSelector); // Try again with the newly generated fixed selector
        }
    }

    @Tool("Retrieves text content from a specific selector to assert test correctness")
    public String getElementText(@P("The CSS selector path to read text from") String selector) {
        try {
            System.out.println("[TOOL] Action: Reading text from -> " + selector);
            return page.textContent(selector);
        } catch (Exception e) {
            System.out.println("[TOOL] Warning: Element read failed! Initiating self-healing...");
            String fixedSelector = healer.healBrokenSelector(page, selector, "Read text content");
            return page.textContent(fixedSelector);
        }
    }
}