package com.jagath.bitly.controller;
import com.jagath.bitly.service.Urlservice;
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
        public Urlcontroller(Urlservice urlService) {
            this.urlservice = urlService;
        }// Endpoint 1: Shorten a URL
        @PostMapping("/api/v1/shorten")
        public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, String> request) {
            String longUrl = request.get("longUrl");
            if (longUrl == null || longUrl.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "longUrl parameter is required"));}
            String shortCode = urlservice.shortenUrl(longUrl);
            return ResponseEntity.ok(Map.of(
                    "shortCode", shortCode,
                    "shortUrl", "http://localhost:8080/" + shortCode));}
        // Endpoint 2: Redirect short URL to long URL
        @GetMapping("/{shortCode}")
        public ResponseEntity<Void> redirectToLongUrl(@PathVariable String shortCode) {
            String longUrl = urlservice.getLongUrl(shortCode);
            if (longUrl == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
            // Return HTTP 302 Found redirecting to the destination URL
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(longUrl))
                    .build();
        }
    }

