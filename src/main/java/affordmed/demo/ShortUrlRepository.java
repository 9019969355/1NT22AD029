package affordmed.demo;

import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ShortUrlRepository {
    private ConcurrentHashMap<String, ShortUrl> store = new ConcurrentHashMap<>();

    public void save(ShortUrl url) {
        store.put(url.getShortcode(), url);
    }

    public ShortUrl findByShortcode(String code) {
        return store.get(code);
    }

    public boolean exists(String code) {
        return store.containsKey(code);
    }
}
