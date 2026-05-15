package org.example.browserworkerservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.browserworkerclient.dto.FetchResult;
import org.example.browserworkerclient.dto.FetcherRequest;
import org.example.browserworkerservice.service.FetcherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class FetcherController {

    private final FetcherService browserService;

    @PostMapping("/fetcher")
    public FetchResult scrape(@RequestBody FetcherRequest  fetcherRequest) {
        return browserService.fetch(fetcherRequest);
    }
}
