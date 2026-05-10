package org.example.browserworker;

import jakarta.validation.constraints.NotBlank;

public record ProductScrapeRequest(
        @NotBlank
        String url) {}