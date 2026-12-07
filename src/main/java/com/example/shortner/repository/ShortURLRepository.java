package com.example.shortner.repository;

import com.example.shortner.entity.ShortURL;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShortURLRepository extends JpaRepository<ShortURL, Long> {
    ShortURL findByShortUrl(String shortUrl);
    ShortURL findByLongUrl(String longUrl);
}
