package com.jagath.bitly.service;
import com.jagath.bitly.model.Urlmapping;
import com.jagath.bitly.repository.Urlrepo;
import com.jagath.bitly.util.IDgenerator;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
 public class Urlservice {
    private Urlrepo urlrepo;
    private IDgenerator IDgenerator;

    public Urlservice(Urlrepo urlrepo, IDgenerator IDgenerator) {
        this.urlrepo = urlrepo;
        this.IDgenerator = IDgenerator;
    }
    // Production Service Core Layer
    // CRITICAL: Ensure 'String longurl' is declared inside the method parentheses!
    public String shortenUrl(String longurl) {

        // 1. Hunt inside the long_url column for the real website link
        Optional<Urlmapping> existingmapping = urlrepo.findBylongurl(longurl);
        if (existingmapping.isPresent()) {
            return existingmapping.get().getShortCode();
        }

        // 2. Fallback execution path if it is a fresh destination address
        String shortCode = IDgenerator.generateShortCode();
        Urlmapping mapping = new Urlmapping(shortCode, longurl);

        // 3. Save to your containerized warehouse
        urlrepo.save(mapping);

        return shortCode;
    }

    // Pipeline for resolving a clicked link
    public String getLongUrl(String shortCode) {
        return urlrepo.findById(shortCode)
                .map(Urlmapping::getlongurl)
                .orElseThrow(() -> new IllegalArgumentException("Short code does not exist!")).toString();
    }
}