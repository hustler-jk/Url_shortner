package com.jagath.bitly.repository;
import com.jagath.bitly.model.Urlmapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Urlrepo extends JpaRepository<Urlmapping, Long> {
   Optional<Urlmapping> findByShortUrl(String shortUrl);
   boolean  existsByShortUrl(String shortUrl);
}