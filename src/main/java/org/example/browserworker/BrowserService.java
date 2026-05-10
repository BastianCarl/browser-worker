package org.example.browserworker;

import com.microsoft.playwright.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

    private final Browser browser;

    @Autowired
    private EmagScraper scraper;

    public BrowserService(
            PlaywrightConfig manager
    ) {

        this.browser = manager.browser();
    }

    public ProductScrapeResponse scrape(
            String url
    ) {
        return scraper.scrape(
                browser,
                url
        );
    }
}