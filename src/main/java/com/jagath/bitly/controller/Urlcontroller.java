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

     public Urlcontroller(Urlservice urlservice) {
         this.urlservice = urlservice;
     }

     @PostMapping("/shorten")
     public ResponseEntity<String> createShortLink(@RequestBody Map<String, String> request) {
         // 1. Safely parse the JSON payload and pull out ONLY the clean link text
         String cleanUrl = request.get("longurl");

         // 2. Pass the clean string ("https://github.com/jk-hustler") to get shortened
         String shortCode = urlservice.shortenUrl(cleanUrl);
         return ResponseEntity.ok(shortCode);
     }

     // Intercepts browser requests (e.g., http://localhost:8080/cb)
     @GetMapping("/{shortCode}")
     public ResponseEntity<Void> handleRedirect(@PathVariable String shortCode) {
         // Calculates the numeric ID and reads the target URL row
         String destinationUrl = urlservice.getLongUrl(shortCode);

         // Triggers the universal browser redirection tripwire
         return ResponseEntity.status(HttpStatus.FOUND)
                 .location(URI.create(destinationUrl))
                 .build();
     }
 }