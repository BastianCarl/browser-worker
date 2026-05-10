package org.example.browserworker;

public record ProductScrapeResponse(
        String title,
        String price) { }