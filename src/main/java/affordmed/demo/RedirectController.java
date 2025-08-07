package affordmed.demo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.view.RedirectView;

import java.time.LocalDateTime;

@Controller
public class RedirectController {

    @Autowired
    private UrlShortenerService service;

    @GetMapping("/{shortcode}")
    public RedirectView redirect(@PathVariable String shortcode, HttpServletRequest request) {
        ShortUrl url = service.getOriginalUrl(shortcode);
        url.incrementClick();

        ClickInfo info = new ClickInfo(
                LocalDateTime.now(),
                request.getHeader("referer"),
                request.getRemoteAddr());
        url.addClickInfo(info);

        return new RedirectView(url.getOriginalUrl());
    }
}
