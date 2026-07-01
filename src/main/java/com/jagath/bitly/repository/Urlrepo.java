package com.jagath.bitly.repository;
import com.jagath.bitly.model.Urlmapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Urlrepo extends JpaRepository<Urlmapping, String> {
   Optional<Urlmapping> findBylongurl(String longurl);

}