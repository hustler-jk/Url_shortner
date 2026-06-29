package com.jagath.bitly.controller;

import com.jagath.bitly.service.Urlservice;
import com.jagath.bitly.service.RateLimiterService;// Fix this import path based on your package structure
import jakarta.servlet.http.HttpServletRequest; // Needed to extract user IP
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping
public class Urlcontroller {

    private final Urlservice urlservice;

    @Autowired
    private RateLimiterService rateLimiterService; // 1. Injecting our defense shield

    public Urlcontroller(Urlservice urlservice) {
        this.urlservice = urlservice;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> createShortLink(@RequestBody Map<String, String> request) {
        String cleanUrl = request.get("longurl");
        String shortCode = urlservice.shortenUrl(cleanUrl);
        return ResponseEntity.ok(shortCode);
    }

    // Intercepts browser requests (e.g., http://localhost:8080/cb)
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> handleRedirect(
            @PathVariable String shortCode,
            HttpServletRequest request) { // 2. Added HttpServletRequest here

        // 3. Extract client IP and check the rate limit guard BEFORE doing anything else
        String clientIp = request.getRemoteAddr();
        rateLimiterService.checkRateLimit(clientIp);

        // 4. If limit is safe, proceed with your original lookup and redirection logic
        String destinationUrl = urlservice.getLongUrl(shortCode);

        // Triggers the universal browser redirection tripwire
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(destinationUrl))
                .build();
    }
}