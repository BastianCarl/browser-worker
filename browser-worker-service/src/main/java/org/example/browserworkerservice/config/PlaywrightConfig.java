package org.example.browserworkerservice.config;

import com.microsoft.playwright.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Paths;

@Configuration
public class PlaywrightConfig {

    @Bean(destroyMethod = "close")
    public Playwright playwright() {

        return Playwright.create();
    }

    @Bean(destroyMethod = "close")
    public BrowserContext browserContext(
            Playwright playwright
    ) {

        return playwright.chromium()
                .launchPersistentContext(
                        Paths.get("./playwright-data"),

                        new BrowserType
                                .LaunchPersistentContextOptions()

                                .setHeadless(false)

                                .setViewportSize(1920, 1080)

                                .setUserAgent(
                                        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
                                                "AppleWebKit/537.36 (KHTML, like Gecko) " +
                                                "Chrome/136.0.0.0 Safari/537.36"
                                )

                                .setLocale("en-US")

                                .setTimezoneId("Europe/Bucharest")
                );
    }
}