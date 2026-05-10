package org.example.browserworker.service;

import com.microsoft.playwright.*;
import lombok.RequiredArgsConstructor;
import org.example.browserworker.dto.ProductScrapeResponse;
import org.example.browserworker.scraper.EMAGScraper;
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
