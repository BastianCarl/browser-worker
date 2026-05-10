package org.example.browserworkerclient.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductScrapeRequest(@NotBlank String url) {}
