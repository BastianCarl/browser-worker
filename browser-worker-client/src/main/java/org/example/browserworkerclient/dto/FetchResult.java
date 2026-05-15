package org.example.browserworkerclient.dto;

import java.time.Instant;

public record FetchResult(
        String url,
        int statusCode,
        String html,
        String title,
        Instant fetchedAt
) {}