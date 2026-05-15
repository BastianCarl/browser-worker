package org.example.browserworkerclient.dto;

import java.time.Duration;
import java.util.Map;

public record FetcherRequest(
        String url,
        Map<String, String> headers,
        Duration timeout
) {}