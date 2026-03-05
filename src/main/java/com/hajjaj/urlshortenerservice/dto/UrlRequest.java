package com.hajjaj.urlshortenerservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UrlRequest {
    private String originalUrl;
    private LocalDateTime validity;
}