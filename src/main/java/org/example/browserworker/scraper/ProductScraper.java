package org.example.browserworker.scraper;

import com.microsoft.playwright.Browser;
import org.example.browserworker.dto.ProductScrapeResponse;

public interface ProductScraper {
    ProductScrapeResponse scrape(Browser browser, String url);
}
