package affordmed.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/shorturls")
public class UrlShortenerController {

    @Autowired
    private UrlShortenerService service;

    @PostMapping
    public Map<String, Object> createShortUrl(@RequestBody Map<String, Object> body) {
        String url = (String) body.get("url");
        Integer validity = (body.get("validity") != null) ? (Integer) body.get("validity") : null;
        String shortcode = (String) body.get("shortcode");

        ShortUrl created = service.createShortUrl(url, validity, shortcode);
        Map<String, Object> response = new HashMap<>();
        response.put("shortLink", "http://localhost:8080/" + created.getShortcode());
        response.put("expiry", created.getExpiry().toString());
        return response;
    }

    @GetMapping("/{shortcode}")
    public Map<String, Object> getStats(@PathVariable String shortcode) {
        return service.getStats(shortcode);
    }
}
