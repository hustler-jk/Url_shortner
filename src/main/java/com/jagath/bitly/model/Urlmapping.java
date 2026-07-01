package com.jagath.bitly.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "url_mappings")
public class Urlmapping {

    @Id
    @Column(length = 6)
    private String shortCode; // This IS our 6-character short code!

    @Column(name = "long_url", nullable = false, length = 2048)
    private String longurl;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdat;

    // --- 2. All-Args Constructor (Used by our Service) ---
    public Urlmapping(String shortCode, String longurl) {
        this.shortCode = shortCode;
        this.longurl = longurl;
        this.createdat = LocalDateTime.now();
    }

    public Object getlongurl() {
        return longurl;
    }
}


// --- 1. No-Args Constructor (Required by Hibernate) ---
//    public Urlmapping() {
//    }
// --- 3. Getters and Setters ---
//    public String getId() { return id; }
//    public void setId(String id) { this.id = id; }
//
//    public String getLongurl() { return longurl; }
//    public void setLongurl(String longurl) { this.longurl = longurl; }
//
//    public LocalDateTime getCreatedat() { return createdat; }
//    public void setCreatedat(LocalDateTime createdat) { this.createdat = createdat; }