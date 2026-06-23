package com.jagath.bitly.service;
import com.jagath.bitly.model.Urlmapping;
import com.jagath.bitly.repository.Urlrepo;
import com.jagath.bitly.util.Base62Converter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
 public class Urlservice {
    private Urlrepo urlrepo;
    private Base62Converter base62Converter;
    public Urlservice(Urlrepo urlrepo, Base62Converter base62Converter){
    this.urlrepo = urlrepo;
        this.base62Converter = base62Converter;}

    public String shortenUrl(String longUrl) {
        Optional<Urlmapping> existingmapping = urlrepo.findBylongurl(longUrl);
        if (existingmapping.isPresent()) {
            return (base62Converter.encode(existingmapping.get().getId()));
        }

        Urlmapping mapping = new Urlmapping(longUrl);
        Urlmapping savedMapping = urlrepo.save(mapping);
        return base62Converter.encode(savedMapping.getId());
    }
    // Pipeline for resolving a clicked link
    public String getLongUrl(String shortCode) {
        // 1. Use pure math to decode the short code string back into the row number ID
        Long targetId = base62Converter.decode(shortCode);

        // 2. Perform a primary key lookup to fetch the corresponding long URL destination
        return urlrepo.findById(targetId)
                .map(Urlmapping::getLongurl)
                .orElseThrow(() -> new IllegalArgumentException("Short code does not exist!"));
    }
}

