package affordmed.demo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ShortUrl {
    private String originalUrl;
    private String shortcode;
    private LocalDateTime createdAt;
    private LocalDateTime expiry;
    private int clickCount;
    private List<ClickInfo> clickData;

    public ShortUrl(String originalUrl, String shortcode, LocalDateTime expiry) {
        this.originalUrl = originalUrl;
        this.shortcode = shortcode;
        this.createdAt = LocalDateTime.now();
        this.expiry = expiry;
        this.clickCount = 0;
        this.clickData = new ArrayList<>();
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortcode() {
        return shortcode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public int getClickCount() {
        return clickCount;
    }

    public List<ClickInfo> getClickData() {
        return clickData;
    }

    public void incrementClick() {
        this.clickCount++;
    }

    public void addClickInfo(ClickInfo info) {
        this.clickData.add(info);
    }
}
