package org.example.browserworkerservice.service;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.FetchResult;
import org.example.browserworkerclient.dto.FetcherRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class FetcherService {

    private final BrowserContext browserContext;

    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;

    private static final String USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
                    "AppleWebKit/537.36 (KHTML, like Gecko) " +
                    "Chrome/136.0.0.0 Safari/537.36";

    public FetchResult fetch(FetcherRequest request) {

        Page page = browserContext.newPage();

        try {

            page.setViewportSize(
                    VIEWPORT_WIDTH,
                    VIEWPORT_HEIGHT
            );

            Response response = page.navigate(
                    request.url(),
                    new Page.NavigateOptions()
                            .setTimeout(request.timeout().toMillis())
            );

            page.waitForLoadState(LoadState.DOMCONTENTLOADED);

            page.waitForTimeout(
                    ThreadLocalRandom.current()
                            .nextInt(1500, 4000)
            );

            String html = page.content();

            return new FetchResult(
                    page.url(),
                    response != null ? response.status() : 0,
                    html,
                    page.title(),
                    Instant.now()
            );

        } finally {

            page.close();
        }
    }
}