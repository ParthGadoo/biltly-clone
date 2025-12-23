package com.dd.biltlyclone.service;

import com.dd.biltlyclone.dto.UrlRequestDto;
import com.dd.biltlyclone.dto.UrlResponseDto;
import com.dd.biltlyclone.entity.Url;
import com.dd.biltlyclone.repository.UrlRepository;
import com.dd.biltlyclone.utils.Base62Encoder;
import io.seruco.encoding.base62.Base62;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.util.Optional;

@Slf4j
@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final UrlCounterService counterService;
    private final Base62Encoder encoder;
    public UrlService(UrlRepository urlRepository, UrlCounterService counterService, Base62Encoder encoder){
        this.urlRepository = urlRepository;
        this.counterService = counterService;
        this.encoder = encoder;
    }

    public UrlResponseDto generateShortUrl(UrlRequestDto request){
        String shortUrl = null;
        String longUrl = request.getLongUrl();

        long id = counterService.getNextId();
        shortUrl = encoder.encode(id);

        Url dbEntry = new Url();
        dbEntry.setShortUrl(shortUrl);
        dbEntry.setLongUrl(longUrl);
        LocalDate currentDate = LocalDate.now();
        dbEntry.setCreatedOn(currentDate);
        dbEntry.setExpirationDate(currentDate.plusMonths(6));

        urlRepository.save(dbEntry);

        return new UrlResponseDto(shortUrl);
    }
    public UrlResponseDto getLongUrl(String shortUrl){
        Optional<Url> longUrl = urlRepository.findByShortUrl(shortUrl);
        if(longUrl.isEmpty()){
            return null;
        }
        LocalDate currentDate = LocalDate.now();
        LocalDate urlExpirationDate = longUrl.get().getExpirationDate();
        if(currentDate.isAfter(urlExpirationDate)){
            urlRepository.delete(longUrl.get());
            return null;
        }
        return new UrlResponseDto(longUrl.get().getLongUrl());
    }

    public UrlResponseDto getShortUrl(String longUrl){
        Optional<Url> shortUrl = urlRepository.findByLongUrl(longUrl);
        return shortUrl.map(url -> new UrlResponseDto(url.getShortUrl())).orElse(null);
    }
}
