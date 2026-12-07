package com.example.shortner.controller;

import com.example.shortner.service.UrlShortnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1")
public class UrlShortnerController {

    private final UrlShortnerService urlShortnerService;

    public UrlShortnerController(UrlShortnerService urlShortnerService) {
        this.urlShortnerService = urlShortnerService;
    }

    @PostMapping("/data/shorten")
    public ResponseEntity<String> urlShortner(@RequestParam String longUrl) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(urlShortnerService.shortenUrl(longUrl));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                             .location(URI.create(urlShortnerService.redirect(shortUrl)))
                             .build();
    }
}
