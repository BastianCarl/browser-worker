package org.example.browserworker;

import com.microsoft.playwright.*;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PlaywrightConfig {

    private final Playwright playwright;
    private final Browser browser;

    public PlaywrightConfig() {

        this.playwright = Playwright.create();

        this.browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(true)
        );
    }

    public Browser browser() {
        return browser;
    }

    @PreDestroy
    public void close() {
        browser.close();
        playwright.close();
    }
}