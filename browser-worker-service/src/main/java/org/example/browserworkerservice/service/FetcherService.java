package org.example.browserworkerservice.service;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.FetchResult;
import org.example.browserworkerclient.dto.FetcherRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class FetcherService {

    private final Browser browser;

    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;

    private static final String USER_AGENT =
            "Mozilla/5.0";

    public FetchResult fetch(FetcherRequest request) {

        try (BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(VIEWPORT_WIDTH, VIEWPORT_HEIGHT)
                        .setUserAgent(USER_AGENT)
        )) {

            Page page = context.newPage();

            Response response = page.navigate(
                    request.url(),
                    new Page.NavigateOptions()
                            .setTimeout(request.timeout().toMillis())
            );

            page.waitForLoadState(LoadState.NETWORKIDLE);

            String html = page.content();

            return new FetchResult(
                    page.url(),
                    response != null ? response.status() : 0,
                    html,
                    page.title(),
                    Instant.now()
            );
        }
    }
}
