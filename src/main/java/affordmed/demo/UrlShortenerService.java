package affordmed.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class UrlShortenerService {

    @Autowired
    private ShortUrlRepository repository;

    public ShortUrl createShortUrl(String url, Integer validity, String shortcode) {
        if (shortcode == null || shortcode.isEmpty()) {
            shortcode = generateRandomCode();
        } else if (repository.exists(shortcode)) {
            throw new RuntimeException("Shortcode already exists");
        }

        int duration = (validity == null) ? 30 : validity;
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(duration);

        ShortUrl shortUrl = new ShortUrl(url, shortcode, expiry);
        repository.save(shortUrl);
        return shortUrl;
    }

    public ShortUrl getOriginalUrl(String shortcode) {
        ShortUrl s = repository.findByShortcode(shortcode);
        if (s == null || s.getExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Shortcode expired or not found");
        }
        return s;
    }

    public Map<String, Object> getStats(String shortcode) {
        ShortUrl s = repository.findByShortcode(shortcode);
        if (s == null) {
            throw new RuntimeException("Shortcode not found");
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("clickCount", s.getClickCount());
        stats.put("originalUrl", s.getOriginalUrl());
        stats.put("createdAt", s.getCreatedAt());
        stats.put("expiry", s.getExpiry());
        stats.put("clickData", s.getClickData());

        return stats;
    }

    private String generateRandomCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        do {
            sb.setLength(0);
            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt(rand.nextInt(chars.length())));
            }
        } while (repository.exists(sb.toString()));
        return sb.toString();
    }
}
