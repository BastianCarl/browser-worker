package org.example.browserworker;

import com.microsoft.playwright.Browser;

public interface ProductScraper {
    ProductScrapeResponse scrape(
            Browser browser,
            String url
    );
}