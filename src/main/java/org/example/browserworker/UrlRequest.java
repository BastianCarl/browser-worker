package org.example.browserworker;

import jakarta.validation.constraints.NotBlank;
public record UrlRequest(
        @NotBlank
        String url) { }