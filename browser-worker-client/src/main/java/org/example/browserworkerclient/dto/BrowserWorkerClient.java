package org.example.browserworkerclient.dto;

import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class BrowserWorkerClient {

    private final RestClient restClient;

    private static final String BASE_BROWSER_URI = "/browser";
    private static final String SCRAPE_URI = BASE_BROWSER_URI + "/scrape";

    public ProductScrapeResponse scrape(String url) {
        return restClient
                .post()
                .uri(SCRAPE_URI)
                .body(new ProductScrapeRequest(url))
                .retrieve()
                .body(ProductScrapeResponse.class);
    }
}