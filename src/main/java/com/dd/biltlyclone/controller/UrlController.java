package com.dd.biltlyclone.controller;

import com.dd.biltlyclone.dto.UrlRequestDto;
import com.dd.biltlyclone.dto.UrlResponseDto;
import com.dd.biltlyclone.service.UrlService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/api/urls")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService){
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponseDto> generateShortUrl(@Valid @RequestBody UrlRequestDto request){
        UrlResponseDto shortUrl = null;
        shortUrl = urlService.getShortUrl(request.getLongUrl());
        if(shortUrl == null){
            shortUrl = urlService.generateShortUrl(request);
        }
        return ResponseEntity.ok().body(shortUrl);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<UrlResponseDto> getLongUrl(@PathVariable String shortUrl){

       UrlResponseDto longUrl = urlService.getLongUrl(shortUrl);
        if(longUrl == null){
           return ResponseEntity.status(HttpStatus.NOT_FOUND)
                   .body(null);
       }
       String stringLongUrl = longUrl.getUrl();

        if (!stringLongUrl.startsWith("http://") && !stringLongUrl.startsWith("https://")) {
            stringLongUrl = "https://" + stringLongUrl;
        }
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                .location(URI.create(stringLongUrl))
                .build();
    }
}
