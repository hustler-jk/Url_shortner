package com.jagath.bitly.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name ="Url_mappings" , indexes = {
        @Index(name = "idx_long_url" , columnList = "long_url")
})
public class Urlmapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String longurl;
    @Column (nullable = false , unique = true , length = 10)
    private LocalDateTime createdAt;
    public Urlmapping (String longurl ) {
        this.longurl = longurl;
        this.createdAt = LocalDateTime.now();}
}
