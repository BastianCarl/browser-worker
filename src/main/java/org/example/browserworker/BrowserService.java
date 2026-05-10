package org.example.browserworker;

import com.microsoft.playwright.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrowserService {

    private final Browser browser;
    private final EMAGScraper scraper;

    public ProductScrapeResponse scrape(String url) {
        return scraper.scrape(browser, url);
    }
}
