package com.dd.biltlyclone.service;

import com.dd.biltlyclone.dto.UrlRequestResponseDto;
import com.dd.biltlyclone.entity.Url;
import com.dd.biltlyclone.repository.UrlRepository;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }

    public UrlRequestResponseDto generateShortUrl(String longUrl){
        String shortUrl = new String(DigestUtils.sha256(longUrl), StandardCharsets.UTF_8).substring(0,5);
        Url dbEntry = new Url();
        dbEntry.setShortUrl(shortUrl);
        dbEntry.setLongUrl(longUrl);
        dbEntry.setCreatedOn(LocalDate.now());

        urlRepository.save(dbEntry);

        return new UrlRequestResponseDto(shortUrl);
    }
}
