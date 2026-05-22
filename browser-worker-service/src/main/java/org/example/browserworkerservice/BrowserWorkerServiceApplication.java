package org.example.browserworkerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;
@EnableRetry
@SpringBootApplication
public class BrowserWorkerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BrowserWorkerServiceApplication.class, args);
    }

}
