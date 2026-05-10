package org.example.browserworker.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductScrapeRequest(@NotBlank String url) {}
