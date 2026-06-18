package com.jagath.bitly.service;
import com.jagath.bitly.model.Urlmapping;
import com.jagath.bitly.repository.Urlrepo;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service public class Urlservice {
Urlrepo urlrepo;
public Urlservice(Urlrepo urlrepo){
    this.urlrepo = urlrepo;
}

    public String shortenUrl(String longUrl) {
        String shortUrl;
        do {
            shortUrl = UUID.randomUUID().toString().substring(0, 6);
        } while(urlrepo.existsByShortUrl(shortUrl));
        Urlmapping urlmapping = new Urlmapping();
        urlmapping.setLongUrl(longUrl);
        urlmapping.setShortUrl(shortUrl);
   urlmapping.setCreatedAt(java.time.LocalDateTime.now());

        urlrepo.save(urlmapping);
        return shortUrl;
    }
//     👇 FIX THIS METHOD TO PREVENT CRASHES ON REDIRECTS
    public String getLongUrl(String shorturl) {
        return urlrepo.findByShortUrl(shorturl)
                .map(mapping -> mapping.getLongUrl())
                .orElse(null);
    }

}


