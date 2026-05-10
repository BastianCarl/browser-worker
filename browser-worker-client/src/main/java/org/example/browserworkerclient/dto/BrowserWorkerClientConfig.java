package org.example.browserworkerclient.dto;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class BrowserWorkerClientConfig {

    @Bean
    public BrowserWorkerClient browserWorkerClient() {

        RestClient restClient =
                RestClient.builder().baseUrl("http://localhost:8081").build();

        return new BrowserWorkerClient(restClient);
    }
}
