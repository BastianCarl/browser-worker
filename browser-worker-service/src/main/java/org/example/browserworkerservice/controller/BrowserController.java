package org.example.browserworkerservice.controller;


import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.ProductScrapeRequest;
import org.example.browserworkerclient.dto.ProductScrapeResponse;
import org.example.browserworkerservice.service.BrowserService;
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
