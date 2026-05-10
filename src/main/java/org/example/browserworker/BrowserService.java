package org.example.browserworker;

import com.microsoft.playwright.*;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

    private final Browser browser;

    public BrowserService(
            PlaywrightManager manager
    ) {
        this.browser = manager.browser();
    }

    public String getTitle(String url) {

        BrowserContext context =
                browser.newContext();

        try (context) {
            Page page = context.newPage();
            page.navigate(url);
            return page.title();
        }
    }
}