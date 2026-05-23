package org.example.browserworkerservice.service;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitUntilState;
import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.FetchResult;
import org.example.browserworkerclient.dto.FetcherRequest;
import org.example.browserworkerservice.model.RetryableException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class FetcherService {

    private final BrowserContext browserContext;
    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;

    @Retryable(retryFor = RetryableException.class, backoff = @Backoff(delay = 1000, multiplier = 2))
    public FetchResult fetch(FetcherRequest request) {
        try (Page page = browserContext.newPage()) {
            page.setViewportSize(
                    VIEWPORT_WIDTH,
                    VIEWPORT_HEIGHT
            );

            Response response = page.navigate(
                    request.url(),
                    new Page.NavigateOptions()
                            .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                            .setTimeout(request.timeout().toMillis())
            );

            page.waitForTimeout(
                    ThreadLocalRandom.current().nextInt(1500, 4000)
            );            page.waitForTimeout(ThreadLocalRandom.current().nextInt(1500, 4000));
            String html = page.content();
            return new FetchResult(
                    page.url(),
                    response != null ? response.status() : 0,
                    html,
                    page.title(),
                    Instant.now()
            );
        } catch (PlaywrightException exception) {
            if (isRetryable(exception)) {
                throw new RetryableException();
            }
            throw exception;
        }
    }

    private boolean isRetryable(PlaywrightException e) {
        String message = e.getMessage();
        return message.contains("Timeout")
                || message.contains("ERR_CONNECTION_RESET")
                || message.contains("ERR_CONNECTION_REFUSED")
                || message.contains("ERR_NAME_NOT_RESOLVED")
                || message.contains("503")
                || message.contains("502")
                || message.contains("504");
        }
}