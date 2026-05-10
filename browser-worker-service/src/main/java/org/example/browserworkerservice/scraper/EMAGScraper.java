package org.example.browserworkerservice.scraper;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.example.browserworkerclient.dto.ProductScrapeResponse;
import org.springframework.stereotype.Component;

@Component
public class EMAGScraper implements ProductScraper {

    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;
    private static final int NAVIGATION_TIMEOUT_MS = 30_000;

    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64)";
    private static final String PAGE_TITLE_SELECTOR = "[data-test='page-title']";
    private static final String MAIN_PRICE_SELECTOR = "[data-test='main-price']";

    @Override
    public ProductScrapeResponse scrape(Browser browser, String url) {

        try (BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(VIEWPORT_WIDTH, VIEWPORT_HEIGHT)
                .setUserAgent(USER_AGENT))) {

            Page page = context.newPage();

            page.navigate(url, new Page.NavigateOptions().setTimeout(NAVIGATION_TIMEOUT_MS));

            page.waitForSelector(PAGE_TITLE_SELECTOR);
            page.waitForSelector(MAIN_PRICE_SELECTOR);

            String title = page.locator(PAGE_TITLE_SELECTOR).innerText();
            String priceText = page.locator(MAIN_PRICE_SELECTOR).innerText();

            return new ProductScrapeResponse(title, priceText);
        }
    }
}
