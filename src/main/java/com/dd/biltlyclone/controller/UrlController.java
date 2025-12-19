package com.dd.biltlyclone.controller;

import com.dd.biltlyclone.controller.dto.UrlRequestResponseDto;
import com.dd.biltlyclone.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService){
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlRequestResponseDto> generateShortUrl(@Valid @RequestBody UrlRequestResponseDto url){
        String shortUrl = urlService.generateShortUrl(url.getUrl());
        return ResponseEntity.ok().body(new UrlRequestResponseDto(shortUrl));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> getLongUrl(@PathVariable String shortUrl){
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(shortUrl))
                .build();
    }
}
