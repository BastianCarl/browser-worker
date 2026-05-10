package org.example.browserworker.controller;

import lombok.RequiredArgsConstructor;
import org.example.browserworker.service.BrowserService;
import org.example.browserworker.dto.ProductScrapeRequest;
import org.example.browserworker.dto.ProductScrapeResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/browser")
@RequiredArgsConstructor
public class BrowserController {

    private final BrowserService browserService;

    @PostMapping("/scrape")
    public ProductScrapeResponse scrape(@RequestBody ProductScrapeRequest request) {

        return browserService.scrape(request.url());
    }
}
