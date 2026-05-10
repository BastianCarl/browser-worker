package org.example.browserworkerservice.service;

import com.microsoft.playwright.*;
import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.ProductScrapeResponse;
import org.example.browserworkerservice.scraper.EMAGScraper;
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
