package org.example.browserworker;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/browser")
public class BrowserController {

    private final BrowserService browserService;

    public BrowserController(
            BrowserService browserService
    ) {
        this.browserService = browserService;
    }

    @PostMapping("/title")
    public String getTitle(
            @Valid @RequestBody UrlRequest request
    ) {

        return browserService.getTitle(
                request.url()
        );
    }
}