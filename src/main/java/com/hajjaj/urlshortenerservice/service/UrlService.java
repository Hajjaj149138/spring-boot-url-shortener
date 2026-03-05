package com.hajjaj.urlshortenerservice.service;

import com.hajjaj.urlshortenerservice.entity.UrlMapping;
import com.hajjaj.urlshortenerservice.repository.UrlRepository;
import com.hajjaj.urlshortenerservice.exception.UrlException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UrlService {
    @Autowired private UrlRepository repository;

    public UrlMapping shortenUrl(String originalUrl, LocalDateTime validity) {
        return repository.findByOriginalUrl(originalUrl)
                .orElseGet(() -> {
                    String code = UUID.randomUUID().toString().substring(0, 8);
                    UrlMapping mapping = UrlMapping.builder()
                            .originalUrl(originalUrl)
                            .shortCode(code)
                            .expiresAt(validity)
                            .build();
                    return repository.save(mapping);
                });
    }

    public UrlMapping getOriginal(String code) {
        UrlMapping mapping = repository.findByShortCode(code)
                .orElseThrow(() -> new UrlException("URL not found"));

        if (LocalDateTime.now().isAfter(mapping.getExpiresAt())) {
            throw new UrlException("url expired");
        }
        return mapping;
    }
}