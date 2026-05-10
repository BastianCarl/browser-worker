package org.example.browserworker;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/browser")
@RequiredArgsConstructor
public class BrowserController {

    private final BrowserService browserService;

    @PostMapping("/scrape")
    public ProductScrapeResponse scrape(@RequestBody ProductScrapeRequest request) {

        return browserService.scrape(
                request.url()
        );
    }
}