package com.jagath.bitly.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name ="Url_mappings")
public class Urlmapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false,  unique = true)
    private String longUrl;
    @Column (nullable = false , unique = true , length = 10)
    private String shortUrl;
    @Column(nullable = false, unique = true)
    private LocalDateTime createdAt;
    public Urlmapping (String longUrl, String shortUrl) {
        this.longUrl = longUrl;
        this.shortUrl = shortUrl;
    }

}
