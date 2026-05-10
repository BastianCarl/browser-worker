package org.example.browserworkerservice.scraper;

import com.microsoft.playwright.Browser;
import org.example.browserworkerclient.dto.ProductScrapeResponse;


public interface ProductScraper {
    ProductScrapeResponse scrape(Browser browser, String url);
}
