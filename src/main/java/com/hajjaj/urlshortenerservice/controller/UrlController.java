package com.hajjaj.urlshortenerservice.controller;

import com.hajjaj.urlshortenerservice.dto.ApiResponse;
import com.hajjaj.urlshortenerservice.dto.UrlRequest;
import com.hajjaj.urlshortenerservice.entity.UrlMapping;
import com.hajjaj.urlshortenerservice.service.UrlService;
import com.hajjaj.urlshortenerservice.exception.UrlException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/api/shorten")
    public ResponseEntity<ApiResponse<UrlMapping>> shorten(@RequestBody UrlRequest request) {
        UrlMapping mapping = urlService.shortenUrl(request.getOriginalUrl(), request.getValidity());
        return ResponseEntity.ok(new ApiResponse<>(true, "Shortened successfully", mapping));
    }

    @GetMapping("/r/{shortCode}")
    public ResponseEntity<?> getUrl(@PathVariable String shortCode) {
        try {
            UrlMapping mapping = urlService.getOriginal(shortCode);
            return ResponseEntity.ok(Map.of(
                    "originalUrl", mapping.getOriginalUrl(),
                    "expiresAt", mapping.getExpiresAt()
            ));
        } catch (UrlException e) {
            return ResponseEntity.status(HttpStatus.GONE).body(e.getMessage());
        }
    }
}