package com.example.shortner.service;

import com.example.shortner.entity.ShortURL;
import com.example.shortner.repository.ShortURLRepository;
import com.example.shortner.util.SnowFlakeIdGenerator;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.Objects;

@Service
public class UrlShortnerService {
    private final ShortURLRepository shortUrlRepository;
    private final SnowFlakeIdGenerator snowFlakeIdGenerator;

    public UrlShortnerService(ShortURLRepository shortUrlRepository, SnowFlakeIdGenerator snowFlakeIdGenerator) {
        this.shortUrlRepository = shortUrlRepository;
        this.snowFlakeIdGenerator = snowFlakeIdGenerator;
    }

    public String shortenUrl(String longUrl) {
        ShortURL entity = this.shortUrlRepository.findByLongUrl(longUrl);
        if (Objects.isNull(entity)) {
            long id = snowFlakeIdGenerator.nextId();
            byte[] bytes = ByteBuffer.allocate(Long.BYTES)
                                     .putLong(id)
                                     .array();
            String shortUrl = Base64.getUrlEncoder()
                                    .withoutPadding()
                                    .encodeToString(bytes);
            this.shortUrlRepository.save(new ShortURL(id, shortUrl, longUrl));
            return shortUrl;
        }
        return entity.getShortUrl();
    }

    public String redirect(String shortUrl) {
        ShortURL entity = this.shortUrlRepository.findByShortUrl(shortUrl);
        if (Objects.isNull(entity)) {
            throw new RuntimeException("Invalid shortUrl provided");
        }
        return entity.getLongUrl();
    }
}
