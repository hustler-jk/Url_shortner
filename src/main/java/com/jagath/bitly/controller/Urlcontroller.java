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
@RequestMapping("/v2")
public class Urlcontroller {

    private final Urlservice urlservice;

    @Autowired
    private RateLimiterService rateLimiterService; // 1. Injecting our defense shield

    public Urlcontroller(Urlservice urlservice) {
        this.urlservice = urlservice;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody java.util.Map<String, String> payload) {

        // 1. Core Map Extraction: Safely pull the string value assigned to the "longUrl" JSON key
        String actualWebsiteUrl = payload.get("longUrl");

        // 2. Defensive Engineering: Fail-fast validation check
        // If the payload field is empty, null, or full of blank spaces, halt the execution
        // instantly before wasting database connections or CPU cycles.
        if (actualWebsiteUrl == null || actualWebsiteUrl.trim().isEmpty()) {
            return org.springframework.http.ResponseEntity
                    .badRequest()
                    .body("Error Schema Validation Failed: 'longUrl' field is mandatory in JSON body payload!");
        }

        // 3. Service Layer Invocation: Pass the real, extracted website string down the pipeline
        // The service tier catches it via shortenUrl(String longurl), runs checks, and returns the short string code.
        String generatedShortCode = urlservice.shortenUrl(actualWebsiteUrl);

        // 4. Clean HTTP Response Generation: Return the code wrapped inside an HTTP 200 OK wrapper
        return org.springframework.http.ResponseEntity.ok(generatedShortCode);
    }

    // Intercepts browser requests (e.g., http://localhost:8080/cb)
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> handleRedirect(@PathVariable String shortCode, HttpServletRequest request) {
        // 2. Keep your absolute mandatory Redis IP check guard!
        String clientIp = request.getRemoteAddr();
        rateLimiterService.checkRateLimit(clientIp);
        // 3. Keep the fast PostgreSQL primary key look-up!
        String destinationUrl = urlservice.getLongUrl(shortCode);

        // 4. Send the browser flying to the destination website
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(destinationUrl))
                .build();
    }
}