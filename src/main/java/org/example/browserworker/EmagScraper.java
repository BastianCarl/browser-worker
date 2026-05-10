package org.example.browserworker;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.springframework.stereotype.Component;

@Component
public class EmagScraper implements ProductScraper {

    @Override
    public ProductScrapeResponse scrape(
            Browser browser,
            String url) {

        BrowserContext context =
                browser.newContext();

        Page page = context.newPage();

        try {

            page.navigate(url);

            page.waitForSelector("[data-test='page-title']");
            page.waitForSelector("[data-test='main-price']");

            String title = page.locator("[data-test='page-title']").innerText();
            String priceText = page.locator("[data-test='main-price']").innerText();

            return new ProductScrapeResponse(
                   title, priceText
            );
        } finally {

            context.close();
        }
    }
}